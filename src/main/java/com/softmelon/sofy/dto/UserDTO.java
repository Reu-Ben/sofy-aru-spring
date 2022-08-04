package com.softmelon.sofy.dto;

import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.dto.AbstractDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

 	private Long id;

	private String email;

	private String password;

	@Lob
	private String avatar;
/**
	private Boolean isActive;

	private String name;

	private String surname;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked; **/

	@ManyToMany
	private Collection<RoleDTO> authority;

	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
	private UserInformationDTO userInformation;

	//@Column(name = "reset_password_token")
	private String resetPasswordToken;
}
