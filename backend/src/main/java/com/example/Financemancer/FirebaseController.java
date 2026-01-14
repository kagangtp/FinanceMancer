package com.example.Financemancer;

// Package: com.example.Financemancer.controller

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Financemancer.service.FirebaseService;

@RestController // Correct annotation for handling HTTP
@RequestMapping("/firebase")
public class FirebaseController { // Renamed to clearly be the controller

    // Inject the actual business logic service
    private final FirebaseService firebaseService; 

    public FirebaseController(FirebaseService firebaseService) {
        this.firebaseService = firebaseService;
    }

    @GetMapping("/test")
    public String testConnection() throws Exception {
        // Calls the method on the injected service, not itself
        firebaseService.writeTestData(); 
        return "Firebase OK!";
    }
}