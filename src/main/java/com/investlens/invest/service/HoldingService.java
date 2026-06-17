package com.investlens.invest.service;
// import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.*;

import com.investlens.invest.exception.HoldingNotFound;
import com.investlens.invest.model.Holding;
import com.investlens.invest.repository.HoldingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class HoldingService
{
    private final HoldingRepository holdingRepository;

    @Autowired
    public HoldingService (HoldingRepository holdingRepository)
   {
       this.holdingRepository=holdingRepository;
   }

   public List<Holding> getAllHoldings()
   {
    return holdingRepository.findAll();
   }

   public Holding getById(String id)
   {
    return holdingRepository.findById(id)
        .orElseThrow(()-> new HoldingNotFound(id));
   }

   public Holding addHoldings(Holding holding)
   {
    return holdingRepository.save(holding);
   }

   public Holding deleteHoldings(String id)
   {
    Holding holding = getById(id);
    holdingRepository.deleteById(id);
    return holding;
   }

}
