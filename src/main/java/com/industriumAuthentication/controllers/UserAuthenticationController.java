package com.industriumAuthentication.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.industriumAuthentication.dto.LoginRequestDto;
import com.industriumAuthentication.services.UserAuthenticationService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class UserAuthenticationController {

    private final UserAuthenticationService userAuthenticationService;

    @PostMapping("/login")
    public ResponseEntity<String> userLogin(@RequestBody LoginRequestDto request) {

        try {
        	return ResponseEntity.ok(userAuthenticationService.authenticateUser(request));
        }catch(Exception e) {
        	return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
