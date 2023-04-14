package com.softmelon.sofy.dto;

import java.util.HashSet;
import java.util.Set;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.domain.dto.AbstractDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

	@Nullable
	private Long id;

	private String name;

	private String surname;

	private String email;

	private String password;

	private Set<RoleDTO> authority = new HashSet<>();

	private String resetPasswordToken;

	private Boolean isActive;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked;

	private Boolean firstLogin;

	private String avatar;

	private String initials;

	private String contact;

	private String otp;

	private Long expiresIn;

}