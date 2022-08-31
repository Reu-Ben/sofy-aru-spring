package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.response.ProjectsResponse;

@Service
public class ProjectService extends PublicService<Project, ProjectDTO> {

	public List<ProjectsResponse> getAllProjects() {
		return super.findAll().stream().map(project -> new ProjectsResponse(project)).collect(Collectors.toList());
	}

}
