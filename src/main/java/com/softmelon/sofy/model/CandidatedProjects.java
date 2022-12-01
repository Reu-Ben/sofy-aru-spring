package com.softmelon.sofy.model;

import java.util.Date;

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
public class CandidatedProjects extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Date date;

	private String notes;

	@OneToOne
	private Project project;

	@OneToOne
	private CandidationState state;

	@ManyToOne
	private Person candidate;
}
