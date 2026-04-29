package com.mahmoud.microservices.iam_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/validate")
    public String validateUser() {
        return "User is Valid - From IAM Service";
    }
}