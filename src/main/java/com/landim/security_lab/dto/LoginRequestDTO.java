package com.landim.security_lab.dto;

import lombok.Data;

@Data
public class LoginRequestDTO {

    private String email;

    private String password;
}
