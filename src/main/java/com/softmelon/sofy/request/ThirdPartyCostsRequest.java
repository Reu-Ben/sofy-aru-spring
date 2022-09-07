package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class ThirdPartyCostsRequest {

	private Date date;

	private String cost;

	private String notes;

	private Long companyId;
}