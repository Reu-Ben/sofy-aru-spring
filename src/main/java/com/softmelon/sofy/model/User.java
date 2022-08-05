package com.softmelon.sofy.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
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
	private Country country;

	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Role> authority = new HashSet<>();

	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
	private UserInformation userInformation;

	@Column(name = "reset_password_token")
	private String resetPasswordToken;

	@Column(columnDefinition = "boolean default false")
	private Boolean isActive;

	@Column(columnDefinition = "boolean default false")
	private Boolean isCredentialsNonExpired;

	@Column(columnDefinition = "boolean default false")
	private Boolean isAccountNonExpired;

	@Column(columnDefinition = "boolean default false")
	private Boolean isAccountNonLocked;

}
