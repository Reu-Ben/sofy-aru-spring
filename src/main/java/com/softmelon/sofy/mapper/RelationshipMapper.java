package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.RelationshipDTO;
import com.softmelon.sofy.model.Relationship;

@Mapper(componentModel = "spring")
public interface RelationshipMapper extends IMapper<Relationship, RelationshipDTO>{

}
