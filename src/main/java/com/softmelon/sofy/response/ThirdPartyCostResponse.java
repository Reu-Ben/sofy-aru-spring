package com.softmelon.sofy.response;

import java.util.Date;

import lombok.Data;

@Data
public class ThirdPartyCostResponse {

	private Long id;

	private String thirdCost;

	private Date date;

	private String costs;

	private String notes;
}
