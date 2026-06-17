package com.investlens.invest.exception;
 
public class UserNotFoundException  extends RuntimeException
{
    public UserNotFoundException (String id)
    {
        super("User with id "+id+" not found");
    }
}


