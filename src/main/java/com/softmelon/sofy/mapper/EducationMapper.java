package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.EductaionDTO;
import com.softmelon.sofy.model.Eductaion;

@Mapper(componentModel = "spring")
public interface EducationMapper extends IMapper<Eductaion, EductaionDTO> {

}
