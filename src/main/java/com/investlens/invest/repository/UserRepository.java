package com.investlens.invest.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.investlens.invest.model.User;

public interface UserRepository extends MongoRepository<User,String>
{

    
} 
