package com.investlens.invest.service;
// import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.*;

import com.investlens.invest.exception.StockNotFound;
import com.investlens.invest.model.Stock;
import com.investlens.invest.repository.StockRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class StockService
{
    private final StockRepository stockRepository;

    @Autowired
    public StockService (StockRepository stockRepository)
   {
       this.stockRepository=stockRepository;
   }

   public List<Stock> getAllStock()
   {
    return stockRepository.findAll();
   }

   public Stock getById(String id)
   {
    return stockRepository.findById(id)
        .orElseThrow(()-> new StockNotFound(id));
   }

   public Stock addStock(Stock stock)
   {
    return stockRepository.save(stock);
   }

   public Stock deleteStock(String id)
   {
    Stock stock = getById(id);
    stockRepository.deleteById(id);
    return stock;
   }

}
