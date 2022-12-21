package com.softmelon.sofy.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Data
@Entity
public class TeamMember extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	private Project project;

	@OneToOne
	private User member;

	private String cost;

}
