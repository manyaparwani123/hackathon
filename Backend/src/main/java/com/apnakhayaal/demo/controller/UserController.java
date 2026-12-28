
package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.RegistrationRequestDTO;
import com.apnakhayaal.demo.dto.LoginRequestDTO;
import com.apnakhayaal.demo.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody RegistrationRequestDTO request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public Map<String, Object> loginUser(@RequestBody LoginRequestDTO request) {
        return userService.loginUser(request);
    }
}
