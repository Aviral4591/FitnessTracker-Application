package com.project.fitnessTracker.controller;

import com.project.fitnessTracker.dto.LoginRequest;
import com.project.fitnessTracker.dto.LoginResponse;
import com.project.fitnessTracker.dto.RegisterRequest;
import com.project.fitnessTracker.dto.UserResponse;
import com.project.fitnessTracker.model.User;
import com.project.fitnessTracker.repository.UserRepository;
import com.project.fitnessTracker.security.JwtUtils;
import com.project.fitnessTracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok(userService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
       try {
           User user = userRepository.findByEmail(request.getEmail());
           if (user == null) {
               return ResponseEntity.status(401).build();
           }
           if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
               return ResponseEntity.status(401).build();
           }
           String token = jwtUtils.generateToken(user.getId(), user.getRole().name());
           return ResponseEntity.ok(new LoginResponse(token, userService.mapToResponse(user)));
       } catch (AuthenticationException e) {
           return ResponseEntity.status(401).build();
       }
    }

}
