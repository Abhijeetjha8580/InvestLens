package com.investlens.invest.exception;
 
public class StockNotFound  extends RuntimeException
{
    public StockNotFound (String id)
    {
        super("User with id "+id+" not found");
    }
}


