package com.softmelon.sofy.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.request.LoginRequest;
import com.softmelon.sofy.response.LoginResponse;
import com.softmelon.sofy.security.UserDetailsImplementatation;
import com.softmelon.sofy.security.utils.JwtUtil;

@Service
public class UserSecurityService {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private JwtUtil jwtUtil;

	public LoginResponse login(LoginRequest loginRequest) {

		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		} catch (BadCredentialsException e) {
			throw new BadCredentialsException("The specified login details are invalid!");
		}

		UserDetailsImplementatation userDetails = (UserDetailsImplementatation) userDetailsService
				.loadUserByUsername(loginRequest.getEmail());
		return new LoginResponse(jwtUtil.generateToken(userDetails));
	}
}