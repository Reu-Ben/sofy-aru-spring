package com.softmelon.sofy.response;

import java.util.Date;

import lombok.Data;

@Data
public class ProjectsAvailableResponse {

	private Long id;

	private String company;

	private String type;

	private String description;

	private String projectManager;

	private Date startDate;

	private Date endDate;

	private String state;

	private Integer candidates;

	private Integer timeLines;

}
