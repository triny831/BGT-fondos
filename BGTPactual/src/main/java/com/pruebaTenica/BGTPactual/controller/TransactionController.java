package com.pruebaTenica.BGTPactual.controller;

import com.pruebaTenica.BGTPactual.dto.TransactionResponse;
import com.pruebaTenica.BGTPactual.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{userId}")
    public List<TransactionResponse> getTransactions(@PathVariable String userId) {
        return transactionService.getTransactionByUser(userId);
    }
}
