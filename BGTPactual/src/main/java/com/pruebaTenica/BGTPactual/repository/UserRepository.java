package com.pruebaTenica.BGTPactual.repository;

import com.pruebaTenica.BGTPactual.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}
