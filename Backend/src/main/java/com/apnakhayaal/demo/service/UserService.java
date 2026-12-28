package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.RegistrationRequestDTO;
import com.apnakhayaal.demo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.apnakhayaal.demo.dto.LoginRequestDTO;
import java.util.Map;
@Service
public class UserService {
    UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public String registerUser(RegistrationRequestDTO request){
        if(request.getFullName()==null ||
        request.getFullName().isBlank()){
            throw new RuntimeException("Full name is reqquired");
        }
        if (request.getEmail()==null ||
        request.getEmail().isBlank()){
            throw new RuntimeException("Email is required");
        }
        if(request.getPassword()==null ||
        request.getPassword().length()<8){
            throw new RuntimeException(
                    "Password must contain at least 8 characters");
        }
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        String role = request.getRole();
        if (role == null || role.isBlank()) {
            role = "PATIENT";
        }

        role = role.toUpperCase();

        if (!role.equals("PATIENT") &&
                !role.equals("CAREGIVER")) {
            throw new RuntimeException("Invalid user role");
        }

        String language = request.getPreferredLanguage();

        if (language == null || language.isBlank()) {
            language = "English";
        }

        int result = userRepository.registerUser(
                request.getFullName(),
                request.getAge(),
                request.getEmail().trim().toLowerCase(),
                request.getMobile(),
                encodedPassword,
                role,
                language
        );

        if (result == 1) {
            return "User registered successfully";
        }

        return "User registration failed";
    }
    public Map<String, Object> loginUser(LoginRequestDTO request) {

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new RuntimeException("Password is required");
        }

        String email = request.getEmail().trim().toLowerCase();

        Map<String, Object> user = userRepository.getUserByEmail(email);

        if (user == null) {
            throw new RuntimeException("Invalid email or password");
        }

        String encodedPassword = user.get("password").toString();

        if (!passwordEncoder.matches(request.getPassword(), encodedPassword)) {
            throw new RuntimeException("Invalid email or password");
        }

        Map<String, Object> response = new java.util.HashMap<>();

        response.put("message", "Login successful");
        response.put("userId", user.get("user_id"));
        response.put("fullName", user.get("full_name"));
        response.put("email", user.get("email"));
        response.put("role", user.get("role"));

        return response;
    }
}

