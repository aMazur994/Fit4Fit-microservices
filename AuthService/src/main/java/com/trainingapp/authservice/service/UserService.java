package com.trainingapp.authservice.service;

import com.trainingapp.authservice.dto.RegisterUserDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Component;

@Component
public interface UserService {
    void createNewUser(@Valid RegisterUserDto dto);
}
