package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AbstractDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String email;

	private String avatar;

	private String password;
	
	private String name;

	private String surname;
	
	private RoleDTO authority;

	private Boolean isActive;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked;

}
