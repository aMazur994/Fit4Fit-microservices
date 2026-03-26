package com.trainingapp.authservice.service;

import com.trainingapp.authservice.dto.RegisterUserDto;
import com.trainingapp.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    @Override
    public void createNewUser(RegisterUserDto dto) {
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("User with this email already exists");
        }
        if(userRepository.existsByUsername(dto.getUsername())){
            throw new IllegalArgumentException("User with this username already exists");
        }

    }
}
