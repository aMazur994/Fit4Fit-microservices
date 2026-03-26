package com.trainingapp.authservice.controller;

import com.trainingapp.authservice.dto.RegisterUserDto;
import com.trainingapp.authservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.trainingapp.authservice.util.EndpointList.USER;

@RestController
@RequestMapping(USER)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @PostMapping("/register")
    public void addNewUser(@RequestBody @Valid RegisterUserDto dto){
        userService.createNewUser(dto);
    }
}
