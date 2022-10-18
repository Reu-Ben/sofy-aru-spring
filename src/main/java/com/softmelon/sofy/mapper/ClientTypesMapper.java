package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.ClientTypesDTO;
import com.softmelon.sofy.model.ClientTypes;

@Mapper(componentModel = "spring")
public interface ClientTypesMapper extends IMapper<ClientTypes, ClientTypesDTO> {

}
