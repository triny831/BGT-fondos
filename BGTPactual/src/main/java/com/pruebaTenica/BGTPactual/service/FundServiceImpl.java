package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.dto.SubscribeRequest;
import com.pruebaTenica.BGTPactual.exception.BusinessException;
import com.pruebaTenica.BGTPactual.exception.NotFoundException;
import com.pruebaTenica.BGTPactual.models.Fund;
import com.pruebaTenica.BGTPactual.models.Subscription;
import com.pruebaTenica.BGTPactual.models.Transaction;
import com.pruebaTenica.BGTPactual.models.User;
import com.pruebaTenica.BGTPactual.notification.NotificationFactory;
import com.pruebaTenica.BGTPactual.notification.NotificationService;
import com.pruebaTenica.BGTPactual.repository.FundRepository;
import com.pruebaTenica.BGTPactual.repository.SubscriptionRepository;
import com.pruebaTenica.BGTPactual.repository.TransaccionRepository;
import com.pruebaTenica.BGTPactual.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class FundServiceImpl implements FundService {

    private final UserRepository userRepository;
    private final FundRepository fundRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final TransaccionRepository transaccionRepository;
    private final NotificationFactory notificacionService;

    public FundServiceImpl(UserRepository userRepository, FundRepository fundRepository, SubscriptionRepository subscriptionRepository, TransaccionRepository transaccionRepository, NotificationFactory notificacionService) {
        this.userRepository = userRepository;
        this.fundRepository = fundRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.transaccionRepository = transaccionRepository;
        this.notificacionService = notificacionService;
    }


    @Override
    public void subscribe(String fundId, SubscribeRequest request) {

        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));

        Fund fund = fundRepository.findById(fundId).orElseThrow(() -> new NotFoundException("Found not found"));

        if (user.getBalance() < fund.getMinimunAmount()) {
            throw new BusinessException("No tiene saldo disponible para vincularse al fondo " + fund.getName());
        }

        user.setBalance(user.getBalance() - fund.getMinimunAmount());

        Subscription subscription = new Subscription();
        subscription.setId(UUID.randomUUID().toString());
        subscription.setUserId(user.getId());
        subscription.setFundId(fund.getId());
        subscription.setAmount(fund.getMinimunAmount());
        subscription.setStatus("ACTIVE");
        subscription.setCreatedAt(LocalDateTime.now());

        Transaction transaction = new Transaction();
        transaction.setId(UUID.randomUUID().toString());
        transaction.setUserId(user.getId());
        transaction.setFundId(fund.getId());
        transaction.setAmount(fund.getMinimunAmount());
        transaction.setType("OPEN");
        transaction.setDate(LocalDateTime.now());

        subscriptionRepository.save(subscription);
        transaccionRepository.save(transaction);
        userRepository.save(user);

        NotificationService service = notificacionService.getService(user.getNotificationPreference());
        service.send(user, "Suscription exitosa al fondo " + fund.getName());

    }

    @Override
    public void cancelSubscription(String subscriptionId) {

        Subscription subscription = subscriptionRepository.findById(subscriptionId).orElseThrow(() -> new NotFoundException("Subscription not found"));

        User user = userRepository.findById(subscription.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));

        user.setBalance(user.getBalance() + subscription.getAmount());
        subscription.setStatus("CANCELLED");

        Transaction transaction = new Transaction();
        transaction.setId(UUID.randomUUID().toString());
        transaction.setUserId(user.getId());
        transaction.setFundId(subscription.getFundId());
        transaction.setType("CANCEL");
        transaction.setAmount(subscription.getAmount());
        transaction.setDate(LocalDateTime.now());

        userRepository.save(user);
        subscriptionRepository.save(subscription);
        transaccionRepository.save(transaction);
    }
}
