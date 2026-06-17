package com.investlens.invest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "holdings")
public class Holding 
{
    @Id
    String id;
    String userId;
    String stockSymbol;
    int quantity;
    int  buyPrice;
    int buyDate;

    public Holding(String id,String userId,String stockSymbol,int quantity,int buyPrice,int buyDate)
    {
        this.id=id;
        this.userId=userId;
        this.stockSymbol=stockSymbol;
        this.quantity=quantity;
        this.buyPrice=buyPrice;
        this.buyDate=buyDate;

    }

    public String getId(){ return id;}
    public String getUserId(){ return userId;}
    public String getStockSymbol(){ return stockSymbol;}
    public int getQuantity(){ return quantity;}
    public int getBuyPrice(){ return buyPrice;}
    public int getBuyDate(){ return buyDate;}


}