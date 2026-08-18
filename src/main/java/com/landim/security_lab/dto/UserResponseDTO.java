package com.landim.security_lab.dto;

import com.landim.security_lab.entity.Role;

public record UserResponseDTO(Long id, String name, String email, Role role){
}
