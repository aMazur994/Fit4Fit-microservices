package com.trainingapp.authservice.mapper;

import com.trainingapp.authservice.dto.RegisterUserDto;
import com.trainingapp.authservice.entity.UserEntity;

public class UserMapper {
    public UserEntity mapToEntity(RegisterUserDto dto){
        return UserEntity.builder()
                .username(dto.getUsername())
                .email(dto.getEmail()).build();
    }
}
