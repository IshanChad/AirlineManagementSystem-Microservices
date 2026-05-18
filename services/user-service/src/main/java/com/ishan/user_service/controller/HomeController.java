package com.ishan.user_service.controller;

import com.ishan.payload.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public ApiResponse homeController() {
        return new ApiResponse("Hey everyone, I am user service of airline system ");
    }
}
