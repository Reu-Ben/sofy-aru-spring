package com.softmelon.sofy.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.service.UserService;

@Service
public class UserDetailsServiceImplementation implements UserDetailsService {

	@Autowired
	private UserService userService;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		System.out.println("My custom User Details Service");
		return new UserDetailsImplementatation(userService.findByEmail(email));
	}
}
