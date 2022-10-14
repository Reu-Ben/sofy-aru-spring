package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.PersonTypeDTO;
import com.softmelon.sofy.model.PersonType;

@Mapper(componentModel = "spring")
public interface PersonTypeMapper extends IMapper<PersonType, PersonTypeDTO> {

}
