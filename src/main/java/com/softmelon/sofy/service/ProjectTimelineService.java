package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.softmelon.sofy.dto.BusinessLineDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.ProjectTimeLine;
import com.softmelon.sofy.repository.ProjectTimeLineRepository;
import com.softmelon.sofy.request.CreateProjectTimeLineRequest;
import com.softmelon.sofy.response.ReadProjectTimeLineResponse;
import com.softmelon.sofy.response.TimeLineCardsResponse;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;

@Service
public class ProjectTimelineService extends PublicService<ProjectTimeLine, ProjectTimeLineDTO> {

	@Autowired
	private BusinessLineService businessLineService;

	@Autowired
	private PersonService personService;

	@Autowired
	private ProjectService projectService;

	@Autowired
	private TeamMemberService memberService;

	@Autowired
	private UserService userService;

	private ProjectStateEnum updateProjectState(String activity) {

		if (activity.toLowerCase().contains("definizione")) {

			return ProjectStateEnum.DEFINIZIONE;
		} else

		if (activity.toLowerCase().contains("erogazione")) {

			return ProjectStateEnum.EROGAZIONE;
		} else if (activity.toLowerCase().contains("follow up")) {

			return ProjectStateEnum.FOLLOW_UP;
		} else if (activity.toLowerCase().contains("riunioni") || activity.toLowerCase().contains("formazione")
				|| activity.toLowerCase().contains("nuovi prodotti")
				|| activity.toLowerCase().contains("analisi concorrenza") || activity.toLowerCase().contains("altro")) {
			return ProjectStateEnum.EROGAZIONE;
		} else

			return ProjectStateEnum.NON_DEFINITO;

	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void createTimeLine(CreateProjectTimeLineRequest request) {
		ProjectTimeLineDTO timeLine = new ProjectTimeLineDTO();

		ProjectDTO project = null;
		BusinessLineDTO businessLine = null;

		if (request.getBusinessLineId() != null) {
			businessLine = businessLineService.read(request.getBusinessLineId());
			timeLine.setActivityType(businessLine);

		} else {
			throw new ResourceNotFoundException("Specificare tipo di attività");
		}

		if (request.getCandidateId() != null) {
			timeLine.setCandidate(personService.read(request.getCandidateId()));
		} else {
			timeLine.setCandidate(null);
		}

		timeLine.setDate(request.getDate());
		timeLine.setDetails(request.getActivityDetails());
		if (request.getProjectId() != null) {
			project = projectService.read(request.getProjectId());
			timeLine.setProject(project);

		}
		if (request.getMins() != null) {
			timeLine.setOrigionalMins(request.getMins());
			timeLine.setMins(convertMinsToCents(request.getMins()));
		} else {
			timeLine.setOrigionalMins(0F);
			timeLine.setMins(0F);

		}
		if (request.getHours() != null) {
			timeLine.setHours(request.getHours());

		} else {
			timeLine.setHours(0F);
		}

		if (request.getCollaboratorId() != null) {
			timeLine.setCollaborator(userService.read(request.getCollaboratorId()));

		}
		timeLine.setInvoiced(false);
		super.create(timeLine);
		project.setState(updateProjectState(businessLine.getBusinessLine()));
		projectService.update(project);
	}

	private Float convertMinsToCents(Float mins) {
		return (mins * 100) / 60;
	}

	public List<TimeLineCardsResponse> getCards() {
		return super.findAll()
				.stream()
				.sorted((tLine1, tLine2) -> tLine2.getDate().compareTo(tLine1.getDate()))
				.map(tLine -> new TimeLineCardsResponse(tLine, null))
				.collect(Collectors.toList());
	}

	public void updateTimeLine(Long id, CreateProjectTimeLineRequest request) {
		ProjectTimeLineDTO timeLine = super.read(id);
		BusinessLineDTO activity = null;
		ProjectDTO project = projectService.read(request.getProjectId());
		if (request.getBusinessLineId() != null) {
			activity = businessLineService.read(request.getBusinessLineId());
			timeLine.setActivityType(activity);
		} else {
			throw new ResourceNotFoundException("Specificare tipo di attività");
		}

		if (request.getCandidateId() != null) {
			timeLine.setCandidate(personService.read(request.getCandidateId()));
		} else {
			timeLine.setCandidate(null);
		}

		timeLine.setDate(request.getDate());
		timeLine.setDetails(request.getActivityDetails());

		timeLine.setProject(project);
		if (request.getHours() != null) {
			timeLine.setHours(request.getHours());

		} else {
			timeLine.setHours(0F);
		}

		if (request.getMins() != null) {
			timeLine.setOrigionalMins(request.getMins());
			timeLine.setMins(convertMinsToCents(request.getMins()));
		} else {
			timeLine.setOrigionalMins(0F);
			timeLine.setMins(0F);

		}
		super.update(timeLine);
		project.setState(updateProjectState(activity.getBusinessLine()));
		projectService.update(project);
	}

	public ReadProjectTimeLineResponse getById(Long id) {
		return new ReadProjectTimeLineResponse(super.read(id));
	}

	public List<TimeLineCardsResponse> findAllNonInvoicedByProjectId(Long projectId) {

		List<TimeLineCardsResponse> response = new ArrayList<>();

		((ProjectTimeLineRepository) repository).findAllByProjectId(projectId).forEach(tL -> {
			if (!tL.getInvoiced()) {

				Long memberId = tL.getCollaborator().getId();

				TeamMemberDTO tMember = memberService.findByMemberIdAndProjectId(memberId, projectId);

				response.add(new TimeLineCardsResponse(super.mapper.toDTO(tL), tMember));
			}
		});
		return response;

	}

	public List<ProjectTimeLineDTO> findAllByCollaboratorIdAndProjetId(Long collId, Long pId) {
		return super.mapper
				.toDTO(((ProjectTimeLineRepository) repository).findAllByCollaboratorIdAndProjectId(collId, pId));
	}

	public List<ProjectTimeLineDTO> findAllByCollaboratorId(Long id) {
		return super.mapper.toDTO(((ProjectTimeLineRepository) repository).findAllByCollaboratorId(id));
	}

	public List<ProjectTimeLineDTO> findAllByProjectId(Long projectId) {
		return super.mapper.toDTO(((ProjectTimeLineRepository) repository).findAllByProjectId(projectId));
	}
}