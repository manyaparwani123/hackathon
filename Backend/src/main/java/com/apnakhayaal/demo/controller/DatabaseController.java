package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseController {
    UserRepository userRepository;
    public DatabaseController(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @GetMapping("/api/database/user-count")
    public int getUserCount(){
        return userRepository.getUserCount();
    }
}
