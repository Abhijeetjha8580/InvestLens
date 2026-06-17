package com.investlens.invest.service;
// import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.*;

import com.investlens.invest.exception.UserNotFoundException;
import com.investlens.invest.model.User;
import com.investlens.invest.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class UserService 
{
    private final UserRepository userRepository;

    @Autowired
    public UserService (UserRepository userRepository)
   {
       this.userRepository=userRepository;
   }

   public List<User> getAllUser()
   {
    return userRepository.findAll();
   }

   public User getById(String id)
   {
    return userRepository.findById(id)
        .orElseThrow(()-> new UserNotFoundException(id));
   }

   public User addUser(User user)
   {
    return userRepository.save(user);
   }

   public User DeleteUser(String id)
   {
    User user = getById(id);
    userRepository.deleteById(id);
    return user;
   }

}
