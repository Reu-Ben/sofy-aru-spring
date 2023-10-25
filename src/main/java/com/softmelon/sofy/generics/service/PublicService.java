package com.softmelon.sofy.generics.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.softmelon.sofy.domain.AbstractModel;
import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.mapper.IMapper;

public class PublicService<Entity extends AbstractModel, DTO extends AbstractDTO> implements IPublicService<DTO> {

	@Autowired
	protected GenericRepository<Entity> repository;

	@Autowired
	protected IMapper<Entity, DTO> mapper;

	@Override
	public DTO read(Long id) throws ResourceNotFoundException {
		Optional<Entity> entity = repository.findById(id);

		if (!entity.isPresent()) {
			throw new ResourceNotFoundException(
					"The specified Id isnt present " + this.getClass().getName() + " ID :" + id);
		}
		return mapper.toDTO(entity.get());
	}

	@Override
	public void delete(Long id) {
		DTO dto = read(id);
		delete(dto);
	}

	@Override
	public DTO create(DTO dto) {
		return mapper.toDTO(repository.save(mapper.toEntity(dto)));
	}

	@Override
	public DTO update(DTO dto) {
		read(dto.getId());
		return mapper.toDTO(repository.save(mapper.toEntity(dto)));
	}

	@Override
	public void delete(DTO dto) {
		read(dto.getId());
		repository.delete(mapper.toEntity(dto));
	}

	@Override
	public List<DTO> findAll() {
		return mapper.toDTO(repository.findAll());
	}
}