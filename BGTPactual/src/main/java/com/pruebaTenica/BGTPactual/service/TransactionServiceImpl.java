package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.dto.TransactionResponse;
import com.pruebaTenica.BGTPactual.models.Transaction;
import com.pruebaTenica.BGTPactual.repository.FundRepository;
import com.pruebaTenica.BGTPactual.repository.TransaccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransaccionRepository transaccionRepository;
    private final FundRepository fundRepository;

    public TransactionServiceImpl(TransaccionRepository transaccionRepository, FundRepository fundRepository) {
        this.transaccionRepository = transaccionRepository;
        this.fundRepository = fundRepository;
    }

    @Override
    public List<TransactionResponse> getTransactionByUser(String userId) {

        List<Transaction> transactions = transaccionRepository.findByUserId(userId);

        return transactions.stream().map(t ->
                new TransactionResponse(t.getId(), t.getFundId(), t.getType(), t.getAmount(), t.getDate())).collect(Collectors.toList());
    }
}
