package com.sumit.Finance_Backend_Assignment.Repository;

import com.sumit.Finance_Backend_Assignment.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}