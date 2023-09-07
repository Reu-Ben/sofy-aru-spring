package com.softmelon.sofy.request;

import java.util.Date;
import java.util.List;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;

@Data
public class CreateProjectRequest {

	@Nullable
	private Long companyId;

	@Nullable
	private Long personId;

	private Long businessLineId;

	private String description;

	private Date startDate;

	private Date endDate;

	private Integer hourBudget;

	private Integer minsBudget;

	private Long projectManagerId;

	private String notes;

	private Date predictedInvoiceDate;

	private Float tariff;

	private SexEnum refereeSex;

	private List<Long> projectReferees;

	private String invoiceReferee;

	private ProjectChargeTypeEnum chargeType;

	private ProjectOwnerTypeEnum ownerType;

	@Nullable
	private List<CreateThirdPartyRequest> thirdParties;

	private String name;

	@Nullable
	private List<CreateProjectTeamMembersRequestV1> createProjectTeamMembersRequestV1s;

}