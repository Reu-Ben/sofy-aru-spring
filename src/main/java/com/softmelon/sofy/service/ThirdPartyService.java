package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ThirdPartyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.ThirdParty;
import com.softmelon.sofy.repository.ThirdPartiesRepository;

@Service
public class ThirdPartyService extends PublicService<ThirdParty, ThirdPartyDTO> {

	public List<ThirdPartyDTO> findAllByProjectId(Long projectId) {
		return super.mapper.toDTO(((ThirdPartiesRepository) repository).findAllByProjectId(projectId));
	}
}
