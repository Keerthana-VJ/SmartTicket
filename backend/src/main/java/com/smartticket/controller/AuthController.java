package com.smartticket.controller;

import com.smartticket.dto.LoginRequest;
import com.smartticket.dto.LoginResponse;
import com.smartticket.dto.RegisterRequest;
import com.smartticket.entity.User;
import com.smartticket.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@Valid @RequestBody RegisterRequest request)
    {

        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public LoginResponse loginUser(
            @Valid
            @RequestBody LoginRequest request){
        return userService.loginUser(request);
    }
}
