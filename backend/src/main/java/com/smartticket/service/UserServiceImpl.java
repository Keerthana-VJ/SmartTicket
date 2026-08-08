package com.smartticket.service;

import com.smartticket.dto.LoginRequest;
import com.smartticket.dto.LoginResponse;
import com.smartticket.dto.RegisterRequest;
import com.smartticket.entity.Role;
import com.smartticket.entity.User;
import com.smartticket.exception.EmailAlreadyExistsException;
import com.smartticket.exception.InvalidCredentialsException;
import com.smartticket.repository.UserRepository;
import com.smartticket.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Override
    public User registerUser(RegisterRequest request)
    {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setRole(Role.USER);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    @Override
    public LoginResponse loginUser(LoginRequest request) {
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->
                        new InvalidCredentialsException("Invalid email or password"));


        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token= jwtService.generateToken(user);
        return new LoginResponse("Login Successful",token);
    }

}
