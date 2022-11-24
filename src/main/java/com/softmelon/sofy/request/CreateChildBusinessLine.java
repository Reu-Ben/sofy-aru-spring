package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateChildBusinessLine {

	private Long parentId;

	private String type;
}
