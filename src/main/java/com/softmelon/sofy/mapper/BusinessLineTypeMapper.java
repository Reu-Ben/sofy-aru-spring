package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.BusinessLineTypeDTO;
import com.softmelon.sofy.model.BusinessLineType;

@Mapper(componentModel = "spring")
public interface BusinessLineTypeMapper extends IMapper<BusinessLineType, BusinessLineTypeDTO> {

}
