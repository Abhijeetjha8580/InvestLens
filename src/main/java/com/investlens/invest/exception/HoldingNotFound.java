package com.investlens.invest.exception;
 
public class HoldingNotFound  extends RuntimeException
{
    public HoldingNotFound (String id)
    {
        super("User with id "+id+" not found");
    }
}


