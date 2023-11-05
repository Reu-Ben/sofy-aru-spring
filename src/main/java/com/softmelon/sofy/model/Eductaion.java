package com.softmelon.sofy.model;

import java.util.List;

import javax.persistence.Column;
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
public class Eductaion extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(columnDefinition = "LONGTEXT", length = 50000)
	private String education;

	@ManyToMany
	private List<Language> languages;

	@Column(columnDefinition = "LONGTEXT", length = 50000)
	private String techSkills;

	@Column(columnDefinition = "LONGTEXT", length = 50000)
	private String salary;
}
