package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProjectDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private String projectId;

	private Date startDate;

	private Date endDate;

	private Date predictedInvoiceDate;

	private Integer hoursBudget;

	private Integer minsBudget;

	private UserDTO projectManager;

	private ProjectChargeTypeEnum chargeType;

	private String notes;

	private Float rate;

	private SexEnum refereeSex;

	private String ownerName;

	private List<Long> refreeProjectIds;

	private String invoiceReferee;

	private ProjectStateEnum state;

	private BusinessLineTypeDTO businessline;

	private ProjectOwnerTypeEnum ownerType;

	private Boolean isActive;

	private List<String> projectFiles;

	private String teamMembers;

}