package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.model.CandidationStateHistory;
import com.softmelon.sofy.model.CandidationStateHistoryDTO;

@Mapper(componentModel = "spring")
public interface CandidationStateHistoryMapper extends IMapper<CandidationStateHistory, CandidationStateHistoryDTO> {

}
