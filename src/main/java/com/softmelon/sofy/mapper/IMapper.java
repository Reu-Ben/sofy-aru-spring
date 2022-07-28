package com.softmelon.sofy.mapper;

import org.springframework.stereotype.Component;

@Component
public interface IMapper<Entity, DTO> {

	public Entity toEntity(DTO dto);

	public Iterable<Entity> toEntity(Iterable<DTO> dto);

	public DTO toDTO(Entity entity);

	public Iterable<DTO> toDTO(Iterable<Entity> entity);
}
