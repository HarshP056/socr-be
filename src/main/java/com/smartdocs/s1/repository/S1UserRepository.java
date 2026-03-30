package com.smartdocs.s1.repository;

import com.smartdocs.s1.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface S1UserRepository extends MongoRepository<User, String> {

    Optional<User> findFirstByEmail(String email);

}
