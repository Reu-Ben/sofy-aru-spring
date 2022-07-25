package com.softmelon.engineering.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.softmelon.engineering.exceptions.ResourceNotFoundException;
import com.softmelon.engineering.model.AbstractModel;
import com.softmelon.engineering.repository.AbstractRepository;

public class AbstractService<Entity extends AbstractModel,DTO> {

	@Autowired
	private AbstractRepository<Entity, Entity> abstractRepository;
	
	public DTO read(Long id) throws ResourceNotFoundException{
		//Entity entity = abstractRepository.findById(id);
		return null;
	}
}
