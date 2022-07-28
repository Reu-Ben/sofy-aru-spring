package com.softmelon.sofy.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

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

	private Boolean isActive;

	private String name;

	private String surname;

	private Boolean isCredentialsNonExpired;

	private Boolean isAccountNonExpired;

	private Boolean isAccountNonLocked;

	@ManyToMany
	private Set<Role> authorities = new HashSet<>();

}
