package com.softmelon.sofy.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class ProjectTimeLine extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Date date;

	private Float hours;

	private Float mins;

	@Lob
	@Column(columnDefinition = "LONGTEXT")
	private String details;

	private Float origionalMins;

	@OneToOne
	private User collaborator;

	@OneToOne
	private Person candidate;

	@OneToOne
	private BusinessLine activityType;

	@ManyToOne
	private Project project;

	private Boolean invoiced;

}