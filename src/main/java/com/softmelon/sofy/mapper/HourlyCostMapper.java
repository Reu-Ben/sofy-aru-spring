package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.model.HourlyRate;

@Mapper(componentModel = "spring")
public interface HourlyCostMapper extends IMapper<HourlyRate, HourlyRateDTO> {

}
