package com.industriumAuthentication.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.industriumAuthentication.entities.AuthUserEntity;
import com.industriumAuthentication.repositories.AuthUserRepository;

@Service
public class AuthUserService {
	
	@Autowired
	private AuthUserRepository authUserRepository;
	
	public AuthUserEntity saveAuthUserEntity(AuthUserEntity authUser)  {
		return authUserRepository.save(authUser);
	}
	
}
