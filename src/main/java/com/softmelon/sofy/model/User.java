package com.softmelon.sofy.model;

import javax.persistence.*;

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
	
	private String name;

	private String surname;
	
	@Lob
	private String avatar;
	
	@OneToOne
	private Role authority;
	
 	@OneToOne
	private UserInformation userInformation;

	@Column(name = "reset_password_token")
	private String resetPasswordToken;
	
	@Column(columnDefinition="boolean default false")
	private Boolean isActive;
	
	@Column(columnDefinition="boolean default false")
	private Boolean isCredentialsNonExpired;
	
	@Column(columnDefinition="boolean default false")
	private Boolean isAccountNonExpired;
	
	@Column(columnDefinition="boolean default false")
	private Boolean isAccountNonLocked;
	 

}
