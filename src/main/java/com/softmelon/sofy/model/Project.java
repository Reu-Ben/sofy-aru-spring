package com.softmelon.sofy.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Project extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private String projectId;

	private String description;

	private Date startDate;

	private Date endDate;

	private Date predictedInvoiceDate;

	private String hoursBudget;

	@ManyToOne
	private User projectManager;

	private String notes;

	private String rate;

	@ElementCollection
	private List<Long> refreeProjectIds = new ArrayList<>();

	private String invoiceReferee;

	private ProjectChargeTypeEnum chargeType;

	@OneToMany
	private List<ProjectTimeLine> timeLine;

	private ProjectStateEnum state;

	@OneToOne
	private BusinessLineType businessline;

	private ProjectOwnerTypeEnum ownerType;

	@ManyToMany
	private List<User> team;
	
	@ElementCollection
	private List<String> projectFiles = new ArrayList<>();

	private Boolean isActive;
}