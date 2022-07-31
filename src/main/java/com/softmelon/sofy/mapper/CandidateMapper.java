package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.CandidateDTO;
import com.softmelon.sofy.model.Candidate;

@Mapper(componentModel = "spring")
public interface CandidateMapper extends IMapper<Candidate, CandidateDTO>{

}
