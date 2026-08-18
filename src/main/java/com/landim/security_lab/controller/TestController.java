package com.landim.security_lab.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hi")
    public String auth(){
        return "Hi, Authenticated !";
    }

    @GetMapping("/hello")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String authV2(){
        return "Hello, Authenticated ADMIN !";
    }
}
