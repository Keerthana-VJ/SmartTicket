package com.smartticket.service;
import com.smartticket.dto.RegisterRequest;
import com.smartticket.entity.User;
public interface UserService {
    User registerUser(RegisterRequest request);
}
