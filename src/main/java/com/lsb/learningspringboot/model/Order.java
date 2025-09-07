package com.lsb.learningspringboot.model;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Order {
    public Order() {
        System.out.println("Lazy : initializing Order");
    }
}
