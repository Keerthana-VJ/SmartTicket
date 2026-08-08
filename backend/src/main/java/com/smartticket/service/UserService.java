package com.smartticket.service;
import com.smartticket.dto.LoginRequest;
import com.smartticket.dto.LoginResponse;
import com.smartticket.dto.RegisterRequest;
import com.smartticket.entity.User;
public interface UserService {
    User registerUser(RegisterRequest request);

    LoginResponse loginUser(LoginRequest request);
}
