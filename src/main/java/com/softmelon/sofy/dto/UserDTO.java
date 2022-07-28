package com.softmelon.sofy.dto;

import java.util.HashSet;
import java.util.Set;

import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.model.Role;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class UserDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String email;

	private String password;

	private boolean isActive;

	private String name;

	private String surname;

	private boolean isCredentialsNonExpired;

	private boolean isAccountNonExpired;

	private boolean isAccountNonLocked;

	private Set<Role> authorities = new HashSet<>();

}
