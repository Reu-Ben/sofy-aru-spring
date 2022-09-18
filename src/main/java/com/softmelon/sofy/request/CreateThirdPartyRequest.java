package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateThirdPartyRequest {

	private Long companyId;

	private String notes;

	private String cost;

}
