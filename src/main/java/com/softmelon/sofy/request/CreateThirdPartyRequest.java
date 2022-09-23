package com.softmelon.sofy.request;

import org.springframework.lang.Nullable;

import lombok.Data;

@Data
public class CreateThirdPartyRequest {

	private Long companyId;

	private String notes;

	private String cost;

	@Nullable
	private Long thirdPartyId;

}
