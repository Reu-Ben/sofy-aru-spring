package com.softmelon.sofy.security;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.softmelon.sofy.dto.UserDTO;

public class UserDetailsImplementatation implements UserDetails {

	private static final long serialVersionUID = 1L;

	private UserDTO user;

	public UserDetailsImplementatation(UserDTO user) {
		this.user = user;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Collection<GrantedAuthority> roles = new HashSet<>();
		user.getAuthority().forEach(auth -> {
			roles.add(new SimpleGrantedAuthority(auth.getRole()));
		});
		return roles;
	}

	@Override
	public String getPassword() {
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		return user.getEmail();
	}

	@Override
	public boolean isAccountNonExpired() {
		return user.getIsAccountNonExpired();
	}

	@Override
	public boolean isAccountNonLocked() {
		return user.getIsAccountNonLocked();
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return user.getIsCredentialsNonExpired();
	}

	@Override
	public boolean isEnabled() {
		return user.getIsActive();
	}

	public String getFullName() {
		return user.getName() + " " + user.getSurname();
	}

	public Long getId() {
		return user.getId();
	}

	public String getEmail() {
		return user.getEmail();
	}

	public String getAvatar() {
		return user.getAvatar();
	}

}