package com.example.user_service.service;

import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public ResponseEntity<?> signup(User user) {
        try {
            user.setPassword(encoder.encode(user.getPassword()));
            if (user.getRole() == null) {
                user.setRole("CUSTOMER"); // default role
            }
            User savedUser = userRepository.save(user);
            String token = jwtUtil.generateToken(user.getEmail(), user.getRole() , user.getName());
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Registration successful");
            response.put("token", token);
            response.put("role", user.getRole());
            response.put("userId", savedUser.getId());
            System.out.println("this is the response" + response);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("success", String.valueOf(false));
            errorResponse.put("message", "There is an error during signup: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    public ResponseEntity<?> login(User user) {
        User userDetails = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));
        if (!encoder.matches(user.getPassword(), userDetails.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid Credentials");
        }
        String token = jwtUtil.generateToken(userDetails.getEmail(), userDetails.getRole() , userDetails.getName());
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("role", userDetails.getRole());
        response.put("userId", userDetails.getId());
        System.out.println("this is the response" + response);
        return ResponseEntity.ok(response);
    }


    public ResponseEntity<?> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
}
