package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class HourlyRateRequest {

	private String hourTarriff;

	private String hourCost;

	private Date validFrom;
}
