package com.example.authenservice.repository;

import com.example.authenservice.model.UserAuth;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends MongoRepository<UserAuth, String> {
}
