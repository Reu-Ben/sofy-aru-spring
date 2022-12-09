package com.softmelon.sofy.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Data
@Entity
public class CandidationStateHistory extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	private CandidatedProjects candidation;

	private String state;

	private String date;

}
