package com.example.seller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class BuyerApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(BuyerApplication.class, args);
    }
} 