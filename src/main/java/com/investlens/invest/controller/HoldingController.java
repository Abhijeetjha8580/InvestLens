package com.investlens.invest.controller;
import java.util.*;

import com.investlens.invest.model.Holding;
import org.springframework.web.bind.annotation.*;

import com.investlens.invest.service.HoldingService;

@RestController
@RequestMapping("/holdings")
public class HoldingController 
{  
   private final HoldingService holdingService;
   public HoldingController(HoldingService holdingService)
   {
      this.holdingService=holdingService;
   }


   @GetMapping
public List<Holding> getAllHolding()
{
    return holdingService.getAllHoldings();  
}

   @GetMapping("/{id}")
   public Holding getHoldingById(@PathVariable String id)
   {
    return holdingService.getById(id);
   }

   @PostMapping
   public Holding addHolding(@RequestBody Holding holding)
   {
     return holdingService.addHoldings(holding);
   }

   @DeleteMapping("/{id}")
   public Holding deleteHolding(@PathVariable String id)
   {
    return holdingService.deleteHoldings(id);
   }


}
