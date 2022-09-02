package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.MandateDTO;
import com.softmelon.sofy.model.Mandate;

@Mapper(componentModel = "spring")
public interface MandateMapper extends IMapper<Mandate, MandateDTO> {

}
