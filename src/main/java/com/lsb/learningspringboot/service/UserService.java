package com.lsb.learningspringboot.service;

import com.lsb.learningspringboot.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    Order order;

    public void User() {
        System.out.println("initializing user");
    }
}
