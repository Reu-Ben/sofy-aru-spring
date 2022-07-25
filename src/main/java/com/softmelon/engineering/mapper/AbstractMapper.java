package com.softmelon.engineering.mapper;

import java.util.List;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AbstractMapper<Entity, DTO> {

	public Entity toEntity(DTO dto);

	public DTO toDTO(Entity entity);

	public List<Entity> toEntity(List<DTO> dto);

	public List<DTO> toDTO(List<Entity> entity);
}
