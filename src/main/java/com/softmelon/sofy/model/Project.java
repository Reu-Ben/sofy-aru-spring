package com.softmelon.sofy.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;
import com.softmelon.sofy.staticEnum.SexEnum;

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

	private Date startDate;

	private Date endDate;

	private Date predictedInvoiceDate;

	private Integer hoursBudget;

	private Integer minsBudget;

	private SexEnum refereeSex;

	@ManyToOne
	private User projectManager;

	@Lob
	@Column(columnDefinition = "LONGTEXT")
	private String notes;

	private Float rate;

	@ElementCollection
	private List<Long> refreeProjectIds = new ArrayList<>();

	private String invoiceReferee;

	private ProjectChargeTypeEnum chargeType;

	private ProjectStateEnum state;

	private String ownerName;

	@OneToOne
	private BusinessLineType businessline;

	private ProjectOwnerTypeEnum ownerType;

	@ElementCollection
	private List<String> projectFiles = new ArrayList<>();

	private String teamMembers;

	private Boolean isActive;
}