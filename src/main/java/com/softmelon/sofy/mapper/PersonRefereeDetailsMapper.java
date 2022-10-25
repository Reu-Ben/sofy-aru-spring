package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;
import com.softmelon.sofy.model.PersonRefereeDetails;

@Mapper(componentModel = "spring")
public interface PersonRefereeDetailsMapper extends IMapper<PersonRefereeDetails, PersonRefereeDetailsDTO>{

}
