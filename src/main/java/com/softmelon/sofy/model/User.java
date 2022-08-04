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
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class User extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private String surname;

	private String email;

	@Lob
	private String avatar;

	private String password;

	private boolean isActive = false;

	private String surname;

	private boolean isCredentialsNonExpired;

	private boolean isAccountNonExpired;

	private boolean isAccountNonLocked;
	 
	@OneToOne
	private Country country;

	@OneToOne
	private Role authority;

	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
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



	public User(String name, String surname, String email, String avatar, Country country, Role role) {
		this.name = name;
		this.surname = surname;
		this.email = email;
		this.avatar = avatar;
		this.country = country;
		this.authority = role;
	}

}
