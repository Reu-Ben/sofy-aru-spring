package com.softmelon.sofy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.CandidatedProjects;
import com.softmelon.sofy.model.CandidationStateHistoryDTO;
import com.softmelon.sofy.repository.CandidatedProjectsRepository;
import com.softmelon.sofy.request.UpdateCandidationStateRequest;
import com.softmelon.sofy.response.CandidatedProjectResponse;

@Service
public class CandidatedProjectsService extends PublicService<CandidatedProjects, CandidatedProjectsDTO> {

	@Autowired
	private CandidationStateService candidationStateService;

	@Autowired
	private CandidationStateHistoryService candidationStateHistoryService;

	public List<CandidatedProjectsDTO> findAllByCandidateId(Long candidateId) {
		return super.mapper.toDTO(((CandidatedProjectsRepository) repository).findAllByCandidateId(candidateId));
	}

	public CandidatedProjectsDTO findByProjectIdAndCandidateId(Long projectId, Long candidateId) {
		Optional<CandidatedProjects> project = ((CandidatedProjectsRepository) repository)
				.findByProjectIdAndCandidateId(projectId, candidateId);
		if (project.isPresent()) {
			return super.mapper.toDTO(project.get());
		} else {
			return null;
		}

	}

	public List<CandidatedProjectsDTO> findAllByProjectId(Long projectId) {
		return super.mapper.toDTO(((CandidatedProjectsRepository) repository).findAllByProjectId(projectId));
	}

	// Update CandidationState id
	public void updateCandidationState(UpdateCandidationStateRequest request, Long id) {
		CandidatedProjectsDTO cProjectsDTO = super.read(id);
		cProjectsDTO.setState(candidationStateService.read(request.getStateId()));
		cProjectsDTO.setDate(request.getDate());
		cProjectsDTO.setNotes(request.getNotes());
		cProjectsDTO = super.update(cProjectsDTO);
		CandidationStateHistoryDTO snapshot = new CandidationStateHistoryDTO();
		snapshot.setCandidation(cProjectsDTO);
		snapshot.setDate(cProjectsDTO.getDate().toString().substring(0, 10));
		snapshot.setState(cProjectsDTO.getState().getState());
		candidationStateHistoryService.create(snapshot);
	}

	// Get id, date, state, and notes from CandidatedProject
	public CandidatedProjectResponse getCandidatedProjectResponses(Long candidatedProjectId) {
		return new CandidatedProjectResponse(super.read(candidatedProjectId),
				candidationStateHistoryService.findALlByCandidationId(candidatedProjectId));
	}

}
