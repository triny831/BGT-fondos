package com.pruebaTenica.BGTPactual.repository;

import com.pruebaTenica.BGTPactual.models.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TransaccionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByUserId(String userId);
}
