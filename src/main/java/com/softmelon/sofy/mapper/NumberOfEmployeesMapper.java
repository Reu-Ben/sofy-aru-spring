package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.NumberOfEmployeesDTO;
import com.softmelon.sofy.model.NumberOfEmployees;

@Mapper(componentModel = "spring")
public interface NumberOfEmployeesMapper extends IMapper<NumberOfEmployees, NumberOfEmployeesDTO> {

}
