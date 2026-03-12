package com.pruebaTenica.BGTPactual.repository;

import com.pruebaTenica.BGTPactual.models.Fund;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FundRepository extends MongoRepository<Fund, String> {
}
