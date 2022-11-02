package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class GetPeopleByDateRangeRequest {

	private Date from;

	private Date to;
}
