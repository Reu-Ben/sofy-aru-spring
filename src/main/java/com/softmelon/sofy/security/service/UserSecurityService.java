package com.softmelon.sofy.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.request.LoginRequest;
import com.softmelon.sofy.response.LoginResponse;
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

		String jwtToken = null;

		try {
			System.out.println("trying to Log in");

			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		} catch (BadCredentialsException e) {
			System.out.println("failed Logged in successfully");

			throw new BadCredentialsException("The specified login details are invalid!");
		}
		UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getEmail());
		jwtToken = jwtUtil.generateToken(userDetails);
		System.out.println("TOken is " + jwtToken);
		return new LoginResponse(jwtToken);
	}
}
