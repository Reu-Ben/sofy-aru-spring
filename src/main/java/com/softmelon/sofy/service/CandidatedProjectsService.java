package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.dto.CandidationStateDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.CandidatedProjects;
import com.softmelon.sofy.repository.CandidatedProjectsRepository;
import com.softmelon.sofy.request.UpdateCandidationStateRequest;

@Service
public class CandidatedProjectsService extends PublicService<CandidatedProjects, CandidatedProjectsDTO> {

	@Autowired
	CandidationStateService cService;

	public List<CandidatedProjectsDTO> findAllByCandidateId(Long candidateId) {
		return super.mapper.toDTO(((CandidatedProjectsRepository) repository).findAllByCandidateId(candidateId));
	}

	public CandidatedProjectsDTO findByProjectIdAndCandidateId(Long projectId, Long candidateId) {
		return super.mapper.toDTO(
				((CandidatedProjectsRepository) repository).findByProjectIdAndCandidateId(projectId, candidateId));
	}

	public List<CandidatedProjectsDTO> findAllByProjectId(Long projectId) {
		return super.mapper.toDTO(((CandidatedProjectsRepository) repository).findAllByProjectId(projectId));
	}

	// Update CandidationState id
	public void updateCandidationState(UpdateCandidationStateRequest request, Long projectId) {
		CandidatedProjectsDTO cProjectsDTO = super.read(projectId);
		CandidationStateDTO cStateDTO = cService.read(request.getId());
		cStateDTO.setState(request.getState());
		super.update(cProjectsDTO);
	}
	
}
