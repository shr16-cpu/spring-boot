package com.shivamba.SpringDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
public class UserController {
    @Autowired
    private UserService userService;
    private List<User> usersList = new ArrayList<>();
    @GetMapping("/api/users")
    public List<User> getAllUsers(){
       usersList =  userService.fetchAllUser();
       System.out.println(usersList);
       return usersList;
    }

    @PostMapping("/api/users")
    public List<User> createUser(@RequestBody User user){
        usersList = userService.newUser(user);
        return usersList;
    }
}
