package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class UpdateCandidationStateRequest {
	
	private Long stateId;

	private Date date;

	private String notes;
}
