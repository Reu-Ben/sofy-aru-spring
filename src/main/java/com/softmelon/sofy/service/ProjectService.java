package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.request.CreateProjectRequest;
import com.softmelon.sofy.response.ListOfProjectsResponse;
import com.softmelon.sofy.response.ProjectCardsResponse;
import com.softmelon.sofy.response.ProjectRelatedResponse;
import com.softmelon.sofy.response.ProjectsResponse;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;

@Service
public class ProjectService extends PublicService<Project, ProjectDTO> {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private UserService userService;

	public List<ProjectsResponse> getAllProjects() {
		return super.findAll().stream().map(project -> new ProjectsResponse(project)).collect(Collectors.toList());
	}

	public List<ProjectRelatedResponse> getProjectRelate(Long id) {
		return super.read(id).getRefreeProjects().stream().map(project -> new ProjectRelatedResponse(project))
				.collect(Collectors.toList());
	}

	public void createProject(CreateProjectRequest request) {

		ProjectDTO project = new ProjectDTO();
		CompanyDTO company = null;

		if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.COMPANY.toString())) {
			company = companyService.read(request.getCompanyId());
			List<ProjectDTO> projectReferees = new ArrayList<>();
			Set<ProjectDTO> companyProject = company.getProjects();
			project.setProjectManager(userService.read(request.getProjectManagerId()));
			project.setDescription(request.getDescription());
			project.setEndDate(request.getEndDate());
			project.setStartDate(request.getStartDate());
			project.setRate(request.getTariff());
			project.setInvoiceReferee(request.getInvoiceReferee());
			project.setChargeType(request.getChargeType());
			request.getProjectReferees().forEach(id -> {
				projectReferees.add(super.read(id));
			});
			project.setState(ProjectStateEnum.NON_DEFINITO);
			project.setRefreeProjects(projectReferees);
			project.setChargeType(request.getChargeType());
			project.setHoursBudget(request.getHourBudget());
			project.setNotes(request.getNotes());
			project.setName(request.getName());
			companyProject.add(super.create(project));
			company.setProjects(companyProject);
			companyService.update(company);

		} else if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.PRIVATE.toString())) {

			System.out.println("PRIVATE ");
		}

		List<ProjectDTO> projectReferees = new ArrayList<>();
		project.setProjectManager(userService.read(request.getProjectManagerId()));
		project.setDescription(request.getDescription());
		project.setEndDate(request.getEndDate());
		project.setStartDate(request.getStartDate());
		project.setRate(request.getTariff());
		project.setInvoiceReferee(request.getInvoiceReferee());
		project.setChargeType(request.getChargeType());
		request.getProjectReferees().forEach(id -> {
			projectReferees.add(super.read(id));
		});
		project.setState(ProjectStateEnum.NON_DEFINITO);
		project.setRefreeProjects(projectReferees);
		project.setChargeType(request.getChargeType());
		project.setHoursBudget(request.getHourBudget());
		project.setNotes(request.getNotes());
		project.setName(request.getName());
		super.create(project);
	}

	public List<ListOfProjectsResponse> getListOfprojects() {
		return super.findAll().stream().map(project -> new ListOfProjectsResponse(project))
				.collect(Collectors.toList());
	}

	public List<ProjectCardsResponse> getProjectCards() {
		return super.findAll().stream().map(project -> new ProjectCardsResponse(project)).collect(Collectors.toList());
	}
}