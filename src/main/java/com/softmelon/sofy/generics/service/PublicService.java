package com.softmelon.sofy.generics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.softmelon.sofy.domain.AbstractModel;
import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.mapper.IMapper;

public class PublicService<Entity extends AbstractModel, DTO extends AbstractDTO> implements IPublicService<DTO> {

	@Autowired
	private GenericRepository<Entity> repository;

	@Autowired
	private IMapper<Entity, DTO> mapper;

	@Override
	public DTO read(Long id) throws ResourceNotFoundException {
		Optional<Entity> entity = repository.findById(id);

		if (!entity.isPresent()) {
			throw new ResourceNotFoundException("The specified Id isnt present");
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
		System.out.println("DTO :" + dto.toString());
		Entity e = mapper.toEntity(dto);
		System.out.println("Converted : " +  e.toString());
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
	public Iterable<DTO> findAll() {
		return mapper.toDTO(repository.findAll());
	}
}