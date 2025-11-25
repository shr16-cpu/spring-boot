package com.shivamba.SpringDemo;


import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final AtomicLong counter = new AtomicLong(0);
    private final List<User> usersList = new ArrayList<>();
    public List<User> fetchAllUser(){
        return usersList;
    }
    public List<User> newUser(User user){
        if(user.getId() == null){
            user.setId(UUID.randomUUID());
        }
        usersList.add(user);
        return usersList;
    }
}
