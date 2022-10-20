package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.PersonBelonginListDTO;
import com.softmelon.sofy.model.PersonBelonginList;

@Mapper(componentModel = "spring")
public interface PersonBelonginListMapper extends IMapper<PersonBelonginList, PersonBelonginListDTO> {

}
