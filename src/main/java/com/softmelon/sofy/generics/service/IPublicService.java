package com.softmelon.sofy.generics.service;

import org.springframework.stereotype.Component;

import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;

@Component
public interface IPublicService<DTO extends AbstractDTO> extends SuperService {

	public DTO read(Long id) throws ResourceNotFoundException;

	public void delete(Long id) throws ResourceNotFoundException;

	public DTO create(DTO dto);

	public DTO update(DTO dto);
	
	public void delete(DTO dto);
	
	public Iterable<DTO> findAll();
}
