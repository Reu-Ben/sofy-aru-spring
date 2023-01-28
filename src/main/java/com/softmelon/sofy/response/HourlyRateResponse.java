package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.HourlyRateDTO;

import lombok.Data;

@Data
public class HourlyRateResponse {

	private String hourTarriff;

	private String hourCost;

	private String validFrom;

	public HourlyRateResponse(HourlyRateDTO hourlyRateDTO) {
		hourTarriff = hourlyRateDTO.getHourTarriff();
		hourCost = hourlyRateDTO.getHourCost();
		validFrom = hourlyRateDTO.getValidFrom().toString().substring(0, 10);

	}

}
