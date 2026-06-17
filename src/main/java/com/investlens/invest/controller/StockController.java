package com.investlens.invest.controller;
import java.util.*;

import com.investlens.invest.model.Stock;
import org.springframework.web.bind.annotation.*;

import com.investlens.invest.service.StockService;

@RestController
@RequestMapping("/stocks")
public class StockController 
{  
   private final StockService stockService;
   public StockController(StockService stockService)
   {
      this.stockService=stockService;
   }


   @GetMapping
public List<Stock> getAllStock()
{
    return stockService.getAllStock();  
}

   @GetMapping("/{id}")
   public Stock getStockById(@PathVariable String id)
   {
    return stockService.getById(id);
   }

   @PostMapping
   public Stock addStock(@RequestBody Stock stock)
   {
     return stockService.addStock(stock);
   }

   @DeleteMapping("/{id}")
   public Stock deleteStock(@PathVariable String id)
   {
    return stockService.deleteStock(id);
   }


}
