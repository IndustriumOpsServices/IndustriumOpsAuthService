package com.industriumAuthentication.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.industriumAuthentication.entities.AuthUserEntity;
import com.industriumAuthentication.services.AuthUserService;

@RestController
@RequestMapping("/auth")
public class AuthUserController {
	
	@Autowired
	private AuthUserService authUserService;
	
	@PostMapping("/saveAuthUser")
	public ResponseEntity<AuthUserEntity> saveAuthUser(@RequestBody AuthUserEntity authuser){
		System.out.println(authuser.toString());
		return ResponseEntity.ok(authUserService.saveAuthUserEntity(authuser));
	}
}
