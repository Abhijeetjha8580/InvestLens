package com.investlens.invest.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// @Document(collection="/users")
public class User 
{
    // @Id
    private String id;
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;

    public User(String id,String fullName,String email,String password,String phoneNumber )
    {
        this.id=id;
        this.fullName=fullName;
        this.email=email;
        this.password=password;
        this.phoneNumber=phoneNumber;
    }

    public String getId()
    {
        return id;
    }

     public String getFullName()
    {
        return fullName;
    }

     public String getEmail()
    {
        return email;
    }

     public String getPassword()
    {
        return password;
    }

     public String getPhoneNumber()
    {
        return phoneNumber;
    }  
    
    
    
    
}
