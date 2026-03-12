package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {

    List<TransactionResponse> getTransactionByUser(String userId);
}
