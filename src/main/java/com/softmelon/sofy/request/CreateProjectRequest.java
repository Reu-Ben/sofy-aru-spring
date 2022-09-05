package com.softmelon.sofy.request;

import java.util.Date;
import java.util.List;

import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

import lombok.Data;

@Data
public class CreateProjectRequest {

	private Long companyId;

	private Long mandateId;

	private String description;

	private Date startDate;

	private Date endDate;

	private String hourBudget;

	private Long projectManagerId;

	private String notes;

	private String tariff;

	private List<Long> projectReferees;

	private String invoiceReferee;

	private ProjectChargeTypeEnum chargeType;

	private String thirdPartyCosts;

	private String name;

}
