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

	private boolean isActive;

	private boolean isCredentialsNonExpired;

	private boolean isAccountNonExpired;

	private boolean isAccountNonLocked;

	private RoleDTO authority;

	private CountryDTO country;

	private UserInformationDTO userInformation;

	private String resetPasswordToken;

}
