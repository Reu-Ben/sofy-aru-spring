package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.CandidationStateDTO;
import com.softmelon.sofy.model.CandidationState;

@Mapper(componentModel = "spring")
public interface CandidationStateMapper extends IMapper<CandidationState, CandidationStateDTO> {

}
