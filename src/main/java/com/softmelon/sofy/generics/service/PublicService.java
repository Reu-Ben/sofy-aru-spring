package com.softmelon.sofy.generics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.domain.AbstractModel;
import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.mapper.IMapper;

@Service
public class PublicService<Entity extends AbstractModel, DTO extends AbstractDTO> implements IPublicService<DTO> {

	@Autowired
	private GenericRepository<Entity> repo;

	@Autowired
	private IMapper<Entity, DTO> mapper;

	@Override
	public DTO read(Long id) throws ResourceNotFoundException {
		Optional<Entity> entity = repo.findById(id);
		
		if (entity.isPresent()) {
			
 			return mapper.toDTO(entity.get());
		}
		throw new ResourceNotFoundException("The specified Id isnt present");
		
	}

	@Override
	public void delete(Long id) throws ResourceNotFoundException {
		// TODO Auto-generated method stub

	}

	@Override
	public DTO create(DTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DTO update(DTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(DTO dto) {
		// TODO Auto-generated method stub

	}

}
