package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.ProjectTimeLine;
import com.softmelon.sofy.repository.ProjectTimeLineRepository;
import com.softmelon.sofy.request.CreateProjectTimeLineRequest;
import com.softmelon.sofy.response.ReadProjectTimeLineResponse;
import com.softmelon.sofy.response.TimeLineCardsResponse;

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
		ProjectTimeLineDTO timeLine = new ProjectTimeLineDTO();
		timeLine.setActivityType(businessLineService.read(request.getBusinessLineId()));
		timeLine.setCandidate(personService.read(request.getCandidateId()));
		timeLine.setDate(request.getDate());
		timeLine.setDetails(request.getActivityDetails());
		timeLine.setProject(projectService.read(request.getProjectId()));
		timeLine.setHours(request.getHours());
		timeLine.setMins(convertMinsToCents(request.getMins()));
		timeLine.setCollaborator(userService.read(request.getCollaboratorId()));
		timeLine.setInvoiced(false);
		super.create(timeLine);
	}

	private Float convertMinsToCents(Float mins) {
		return (mins * 100) / 60;
	}

	public List<TimeLineCardsResponse> getCards() {
		return super.findAll().stream().map(tLine -> new TimeLineCardsResponse(tLine)).collect(Collectors.toList());
	}

	public void updateTimeLine(Long id, CreateProjectTimeLineRequest request) {
		ProjectTimeLineDTO timeLine = super.read(id);
		timeLine.setActivityType(businessLineService.read(request.getBusinessLineId()));
		timeLine.setCandidate(personService.read(request.getCandidateId()));
		timeLine.setDate(request.getDate());
		timeLine.setDetails(request.getActivityDetails());
		timeLine.setProject(projectService.read(request.getProjectId()));
		timeLine.setHours(request.getHours());
		timeLine.setInvoiced(false);
		timeLine.setMins(convertMinsToCents(request.getMins()));
		super.update(timeLine);
	}

	public ReadProjectTimeLineResponse getById(Long id) {
		return new ReadProjectTimeLineResponse(super.read(id));
	}

	public List<TimeLineCardsResponse> findAllNonInvoicedByProjectId(Long projectId) {
		return ((ProjectTimeLineRepository) repository).findAllByProjectId(projectId).stream()
				.filter(tline -> !tline.getInvoiced())
				.map(tLine -> new TimeLineCardsResponse(super.mapper.toDTO(tLine))).collect(Collectors.toList());
	}

}