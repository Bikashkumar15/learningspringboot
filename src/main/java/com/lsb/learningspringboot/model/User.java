package com.lsb.learningspringboot.model;

import lombok.Data;

@Data

public class User {
    String username;
    String email;

    public User(String username, String email) {
        this.email = email;
        this.username = username;
    }
}
