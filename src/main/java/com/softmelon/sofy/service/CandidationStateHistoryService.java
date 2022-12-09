package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.CandidationStateHistory;
import com.softmelon.sofy.model.CandidationStateHistoryDTO;
import com.softmelon.sofy.repository.CandidationStateHistoryRepository;

@Service
public class CandidationStateHistoryService extends PublicService<CandidationStateHistory, CandidationStateHistoryDTO> {

	public List<CandidationStateHistoryDTO> findALlByCandidationId(Long id) {
		return super.mapper.toDTO(((CandidationStateHistoryRepository) repository).findAllByCandidationId(id));
	}
}
