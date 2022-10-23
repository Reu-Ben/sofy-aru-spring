package com.softmelon.sofy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.ProjectTimeLine;
import com.softmelon.sofy.request.CreateProjectTimeLineRequest;

@Service
public class ProjectTimelineService extends PublicService<ProjectTimeLine, ProjectTimeLineDTO> {

	@Autowired
	private BusinessLineService businessLineService;

	@Autowired
	private PersonService personService;

	@Autowired
	private ProjectService projectService;

	@Autowired
	private UserService userService;

	@Transactional(propagation = Propagation.REQUIRED)
	public void createTimeLine(CreateProjectTimeLineRequest request) {

		System.out.println("REQUEST OBEJCT " + request.toString());

		ProjectTimeLineDTO timeLine = new ProjectTimeLineDTO();
		timeLine.setActivityType(businessLineService.read(request.getBusinessLineId()));
		timeLine.setCandidate(personService.read(request.getCandidateId()));
		timeLine.setDate(request.getDate());
		timeLine.setDetails(request.getActivityDetails());
		timeLine.setProject(projectService.read(request.getProjectId()));
		timeLine.setHours(request.getHours());
		timeLine.setMins(request.getMins());
		timeLine.setCollaborator(userService.read(request.getCollaboratorId()));
		super.create(timeLine);

	}
}
