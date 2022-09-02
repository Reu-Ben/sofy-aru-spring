package com.softmelon.sofy.model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import lombok.Data;

@Data
@Entity
public class ProjectTimeLine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	private ProjectActivityType activityType;

	private Date date;

	private String hours;

	private String mins;

	private String activityDetails;

	@OneToOne
	private Candidate candidate;
}
