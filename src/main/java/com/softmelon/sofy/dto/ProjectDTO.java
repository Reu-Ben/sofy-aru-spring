package com.softmelon.sofy.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProjectDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private String projectId;

	private String description;

	private Date startDate;

	private Date endDate;

	private Date predictedInvoiceDate;

	private String hoursBudget;

	private UserDTO projectManager;

	private ProjectChargeTypeEnum chargeType;

	private String notes;

	private String rate;

	private List<Long> refreeProjectIds;

	private String invoiceReferee;

	private List<ProjectTimeLineDTO> timeLine;

	private ProjectStateEnum state;

	private BusinessLineTypeDTO businessline;

	private ProjectOwnerTypeEnum ownerType;

	private Boolean isActive;

	private List<String> projectFiles = new ArrayList<>();

	private List<UserDTO> team;
}