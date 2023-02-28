package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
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
	private TeamMemberService memberService;

	@Autowired
	private UserService userService;

	@Transactional(propagation = Propagation.REQUIRED)
	public void createTimeLine(CreateProjectTimeLineRequest request) {
		ProjectTimeLineDTO timeLine = new ProjectTimeLineDTO();

		if (request.getBusinessLineId() != null) {
			timeLine.setActivityType(businessLineService.read(request.getBusinessLineId()));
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
			timeLine.setProject(projectService.read(request.getProjectId()));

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
	}

	private Float convertMinsToCents(Float mins) {
		return (mins * 100) / 60;
	}

	public List<TimeLineCardsResponse> getCards() {
		return super.findAll().stream().map(tLine -> new TimeLineCardsResponse(tLine, null))
				.collect(Collectors.toList());
	}

	public void updateTimeLine(Long id, CreateProjectTimeLineRequest request) {
		ProjectTimeLineDTO timeLine = super.read(id);

		if (request.getBusinessLineId() != null) {
			timeLine.setActivityType(businessLineService.read(request.getBusinessLineId()));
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
		timeLine.setProject(projectService.read(request.getProjectId()));
		if (request.getHours() != null) {
			timeLine.setHours(request.getHours());

		} else {
			timeLine.setHours(0F);
		}

		timeLine.setInvoiced(false);
		if (request.getMins() != null) {
			timeLine.setOrigionalMins(request.getMins());
			timeLine.setMins(convertMinsToCents(request.getMins()));
		} else {
			timeLine.setOrigionalMins(0F);
			timeLine.setMins(0F);

		}
		super.update(timeLine);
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

}