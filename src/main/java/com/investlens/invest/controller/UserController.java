package com.investlens.invest.controller;
import java.util.*;

import com.investlens.invest.model.User;
import com.investlens.invest.service.UserService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController 
{
       private final UserService userService  ; 
       public UserController(UserService userService)
       {
        this.userService=userService;
       }

       @GetMapping
       public List<User> getAllUsers()
       {
        return userService.getAllUser();
       }

       @GetMapping("/{id}")
       public User getUserById(@PathVariable String id)
       {
        return userService.getById(id);
       }

       @PostMapping
       public User addUser(@RequestBody User user)
       {
        return userService.addUser(user);
       }

       @DeleteMapping("/{id}")
       public User deleteUser(@PathVariable String id)
       {
        return userService.DeleteUser(id);
       }
}
