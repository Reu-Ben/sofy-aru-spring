package com.softmelon.sofy.security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity(debug = false)
@Order(SecurityProperties.BASIC_AUTH_ORDER)
public class EntryPoint extends WebSecurityConfigurerAdapter {
	
	@Autowired
	private UserDetailsServiceImplementation userDetailsServiceImplementation;
	
    @Autowired
    private PasswordEncoder userPasswordEncoder;
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception
	{
        auth.userDetailsService(userDetailsServiceImplementation).passwordEncoder(userPasswordEncoder);
	}
	
	

	
	
	
	
}