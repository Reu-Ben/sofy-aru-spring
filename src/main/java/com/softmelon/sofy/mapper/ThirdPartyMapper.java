package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.ThirdPartyDTO;
import com.softmelon.sofy.model.ThirdParty;

@Mapper(componentModel = "spring")
public interface ThirdPartyMapper extends IMapper<ThirdParty, ThirdPartyDTO> {

}
