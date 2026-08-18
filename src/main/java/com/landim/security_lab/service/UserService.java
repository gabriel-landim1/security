package com.landim.security_lab.service;

import com.landim.security_lab.dto.RegisterRequestDTO;
import com.landim.security_lab.dto.UserResponseDTO;
import com.landim.security_lab.entity.Role;
import com.landim.security_lab.entity.User;
import com.landim.security_lab.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO register(RegisterRequestDTO requestDTO){
        var password = passwordEncoder.encode(requestDTO.getPassword());
        User user = new User(null, requestDTO.getName(), requestDTO.getEmail(), password, Role.USER);
        User saved = userRepository.save(user);
        return new UserResponseDTO(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole());
    }
}