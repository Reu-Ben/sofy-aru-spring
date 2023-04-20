package com.softmelon.sofy.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.softmelon.sofy.invoice.IData;
import com.softmelon.sofy.security.UserDetailsServiceImplementation;
import com.softmelon.sofy.security.utils.WordFactory;

@Configuration
public class BeanManager {

	@Autowired
	private WordFactory factory;

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		return new UserDetailsServiceImplementation();
	}

	@Bean
	public IData getHostData() {
		return factory.makeIData();
	}

}
