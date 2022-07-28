package com.softmelon.sofy.mapper;

import org.springframework.stereotype.Component;

import com.softmelon.sofy.domain.AbstractModel;
import com.softmelon.sofy.domain.dto.AbstractDTO;

@Component
public interface IMapper<Entity extends AbstractModel, DTO extends AbstractDTO> {

	public Entity toEntity(DTO dto);

	public Iterable<Entity> toEntity(Iterable<DTO> dto);

	public DTO toDTO(Entity entity);

	public Iterable<DTO> toDTO(Iterable<Entity> entity);
}
