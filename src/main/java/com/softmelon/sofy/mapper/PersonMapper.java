package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.model.Person;

@Mapper(componentModel = "spring")
public interface PersonMapper extends IMapper<Person, PersonDTO> {

}
