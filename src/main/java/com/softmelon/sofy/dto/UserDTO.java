package com.softmelon.sofy.dto;

import javax.persistence.Lob;

import com.softmelon.sofy.domain.dto.AbstractDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.lang.Nullable;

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

	@Lob
	private String avatar;
	
	private CountryDTO country;

	private RoleDTO authority;

	private UserInformationDTO userInformation;

	private String resetPasswordToken;
	
	private Boolean isActive;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked;
	
}
