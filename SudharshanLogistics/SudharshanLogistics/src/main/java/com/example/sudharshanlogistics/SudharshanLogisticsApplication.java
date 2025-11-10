package com.example.sudharshanlogistics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@RestController
@CrossOrigin("*")
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class SudharshanLogisticsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SudharshanLogisticsApplication.class, args);
    }

    @GetMapping("/test")
    private ResponseEntity<?> getMethodName() {
        return ResponseEntity.ok("This is a end point of this project");
    }

}