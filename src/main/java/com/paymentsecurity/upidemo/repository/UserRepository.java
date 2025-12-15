package com.paymentsecurity.upidemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.paymentsecurity.upidemo.model.entity.UserEntity;

//import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<UserEntity, String> {

    Optional<UserEntity> findByUpiId(String upiId);

    boolean existsByUpiId(String upiId);
}
