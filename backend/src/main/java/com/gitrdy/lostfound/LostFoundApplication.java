package com.gitrdy.lostfound;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LostFoundApplication {
    public static void main(String[] args) {
        SpringApplication.run(LostFoundApplication.class, args);
        System.out.println("LostFound application started successfully.");
        System.out.println("Application is now ready to use.");
    }
}
