package com.softmelon.sofy.dto;

import java.util.HashSet;
import java.util.Set;

import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.model.Role;

import lombok.Data;

@Data
public class UserDTO extends AbstractDTO {

	private Long id;

	private String email;

	private String password;

	private Boolean isActive;

	private String name;

	private String surname;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked;

 	private Set<Role> authorities = new HashSet<>();

}
