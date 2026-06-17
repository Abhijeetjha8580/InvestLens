package com.investlens.invest.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.investlens.invest.model.Stock;

public interface StockRepository extends MongoRepository<Stock,String>
{

    
} 
