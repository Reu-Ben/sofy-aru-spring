package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateBusinessLineParentRequest {

	private Long parentId;
	private String type;
}
