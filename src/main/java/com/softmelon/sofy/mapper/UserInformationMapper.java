package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.UserInformationDTO;
import com.softmelon.sofy.model.UserInformation;

@Mapper(componentModel = "spring")
public interface UserInformationMapper extends IMapper<UserInformation, UserInformationDTO> {

}
