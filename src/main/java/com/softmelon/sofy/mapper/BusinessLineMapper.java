package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.BusinessLineDTO;
import com.softmelon.sofy.model.BusinessLine;

@Mapper(componentModel = "spring")
public interface BusinessLineMapper extends IMapper<BusinessLine, BusinessLineDTO> {

}
