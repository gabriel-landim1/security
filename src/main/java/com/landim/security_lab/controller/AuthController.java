package com.landim.security_lab.controller;

import com.landim.security_lab.dto.LoginRequestDTO;
import com.landim.security_lab.dto.RegisterRequestDTO;
import com.landim.security_lab.dto.UserResponseDTO;
import com.landim.security_lab.entity.User;
import com.landim.security_lab.repository.UserRepository;
import com.landim.security_lab.service.JwtService;
import com.landim.security_lab.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, UserRepository userRepository, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody RegisterRequestDTO requestDTO) {
        return ResponseEntity.ok().body(userService.register(requestDTO));
    }

    @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginRequestDTO requestDTO){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(requestDTO.getEmail(),requestDTO.getPassword()));

        User user = userRepository.findByEmail(requestDTO.getEmail()).orElseThrow(() -> new UsernameNotFoundException("Usuario nao encontrado com o email: " + requestDTO.getEmail()));

        String token = jwtService.generateToken(user);

        return ResponseEntity.ok().body(token);
    }
}
