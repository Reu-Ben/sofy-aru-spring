package com.softmelon.sofy.model;

import java.sql.Time;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.InteractionTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
public class Interactions extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private InteractionTypeEnum type;

	@OneToMany(mappedBy = "interaction", cascade = CascadeType.ALL)
	private List<Project> projectName;

	@OneToMany(mappedBy = "interaction", cascade = CascadeType.ALL)
	private List<Candidate> candidate;

	@OneToMany(mappedBy = "interaction", cascade = CascadeType.ALL)
	private List<User> collaborator;

	private String activity;

	private Date date;

	private Time hours;

	@ManyToOne
	private Company company;
}
