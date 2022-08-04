package com.softmelon.sofy.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
public class User extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String email;

	private String password;

	@Lob
	private String avatar;

	private boolean isActive;

	private String name;

	private String surname;

	private boolean isCredentialsNonExpired;

	private boolean isAccountNonExpired;

	private boolean isAccountNonLocked;

	@OneToOne
	private Role authority;

	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
	private UserInformation userInformation;

	@Column(name = "reset_password_token")
	private String resetPasswordToken;
}
