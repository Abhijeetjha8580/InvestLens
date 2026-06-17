package com.investlens.invest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "stocks")
public class Stock 
{
    @Id
    String id;
    String symbol;
    String companyName;
    int currentPrice;
    String  sector;

    public Stock(String id,String symbol,String companyName,int currentPrice,String sector)
    {
        this.id=id;
        this.symbol=symbol;
        this.companyName=companyName;
        this.currentPrice=currentPrice;
        this.sector=sector;
    }

    public String getId(){ return id;}
    public String getSymbol(){ return symbol;}
    public String getCompanyName(){ return companyName;}
    public int getCurrentPrice(){ return currentPrice;}
    public String getSector(){ return sector;}

}