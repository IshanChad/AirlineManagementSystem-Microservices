package com.ishan.airline_core_services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishan.payload.response.ApiResponse;

@RestController
public class HomeController {
    
    @GetMapping
    public ApiResponse homeController(){
        ApiResponse response = new ApiResponse(
            "Hey everyone, I am airline core service & I will manage Airlines, " + 
            "aircraft fleet, aircraft models, " +
            "and operational inventory for the airline system."
        );
        return response;
    }
}
