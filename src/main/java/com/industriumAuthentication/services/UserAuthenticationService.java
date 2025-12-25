package com.industriumAuthentication.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.industriumAuthentication.authFilter.JwtUtil;
import com.industriumAuthentication.dto.LoginRequestDto;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserAuthenticationService {

	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;

	public String authenticateUser(LoginRequestDto request) {

	    try {
	        Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                request.getUsername(),
	                request.getPassword()
	            )
	        );

	        return jwtUtil.generateToken(authentication.getName());

	    } catch (BadCredentialsException ex) {
	        throw new RuntimeException("Invalid username or password");

	    } catch (DisabledException ex) {
	        throw new RuntimeException("Account is disabled");

	    } catch (LockedException ex) {
	        throw new RuntimeException("Account is locked");

	    } catch (Exception ex) {
	        throw new RuntimeException("Authentication failed");
	    }
	}

}
