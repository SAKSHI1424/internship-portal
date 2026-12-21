package com.innovatehive.portal.controller;

import com.innovatehive.portal.dto.AuthResponse;
import com.innovatehive.portal.dto.LoginRequest;
import com.innovatehive.portal.dto.RegisterRequest;
import com.innovatehive.portal.entity.Role;
import com.innovatehive.portal.entity.User;
import com.innovatehive.portal.repository.UserRepository;
import com.innovatehive.portal.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email already registered"));
        }
        User user = new User();
        user.setFullName(req.fullName());
        user.setEmail(req.email());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setRole(Role.CANDIDATE);
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Optional<User> found = userRepository.findByEmail(req.email());
        if (found.isEmpty()
                || !passwordEncoder.matches(req.password(), found.get().getPassword())) {
            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid email or password"));
        }
        User user = found.get();
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return ResponseEntity.ok(
                new AuthResponse(token, user.getRole().name(), user.getFullName()));
    }
}