package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.dto.SubscribeRequest;
import com.pruebaTenica.BGTPactual.models.Fund;
import com.pruebaTenica.BGTPactual.models.Subscription;
import com.pruebaTenica.BGTPactual.models.User;
import com.pruebaTenica.BGTPactual.repository.FundRepository;
import com.pruebaTenica.BGTPactual.repository.SubscriptionRepository;
import com.pruebaTenica.BGTPactual.repository.TransaccionRepository;
import com.pruebaTenica.BGTPactual.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FundServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FundRepository fundRepository;

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @Mock
    private TransaccionRepository transaccionRepository;

    @Mock
    private NotificacionService notificacionService;

    @InjectMocks
    private FundServiceImpl fundService;

    @Test
    void subscribeSuccess() {

        User user = mock(User.class);
        Fund fund = mock(Fund.class);

        SubscribeRequest request = mock(SubscribeRequest.class);

        when((userRepository.findById(anyString()))).thenReturn(Optional.of(user));
        when(fundRepository.findById(anyString())).thenReturn(Optional.of(fund));

        fundService.subscribe(anyString(), request);

        verify(subscriptionRepository, times(1)).save(any());
        verify(transaccionRepository, times(1)).save(any());
        verify(userRepository, times(1)).save(any());
    }

    @Test
    void cancelSubscription() {

        User user = mock(User.class);
        Subscription subscription = mock(Subscription.class);

        when(subscriptionRepository.findById(anyString())).thenReturn(Optional.of(subscription));
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));

        fundService.cancelSubscription(anyString());

        verify(subscriptionRepository).save(any());
        verify(transaccionRepository).save(any());
        verify(userRepository).save(any());
    }
}
