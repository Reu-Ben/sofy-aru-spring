package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
@CrossOrigin("*")
public class ProjectController extends AbstractController<ProjectDTO, Project, ProjectService> {

 

}

