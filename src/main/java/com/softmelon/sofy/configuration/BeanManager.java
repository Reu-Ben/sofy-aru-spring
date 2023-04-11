package com.softmelon.sofy.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.softmelon.sofy.invoice.IData;
import com.softmelon.sofy.invoice.LocalHostConfiguration;
import com.softmelon.sofy.invoice.ServerDataConfiguration;
import com.softmelon.sofy.security.UserDetailsServiceImplementation;

@Configuration
public class BeanManager {

	@Value("${deployServer}")
	private Boolean isServer;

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
		if (isServer) {
			System.out.println("DEPLOYING FOR SERVER");
			return new ServerDataConfiguration();
		} else {
			System.out.println("DEPLOYING FOR LOCALHOST");
			return new LocalHostConfiguration();
		}
	}

}
