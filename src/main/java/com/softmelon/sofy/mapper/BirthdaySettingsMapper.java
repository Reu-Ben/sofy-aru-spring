package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.BirthdaySettingsDTO;
import com.softmelon.sofy.model.BirthdaySettings;

@Mapper(componentModel = "spring")
public interface BirthdaySettingsMapper extends IMapper<BirthdaySettings, BirthdaySettingsDTO> {

}
