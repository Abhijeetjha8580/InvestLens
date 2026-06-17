package com.investlens.invest.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.investlens.invest.model.Holding;

public interface HoldingRepository extends MongoRepository<Holding,String>
{

    
} 
