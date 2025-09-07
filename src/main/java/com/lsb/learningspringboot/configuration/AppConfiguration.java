package com.lsb.learningspringboot.configuration;

import com.lsb.learningspringboot.model.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {
    @Bean
    public User createUserBean() {
        return new User("bikasa", "bikasa@email.com");
    }

    public User createAnotherUserBean() {
        return new User("kumar", "kumar@email.com");
    }
}
