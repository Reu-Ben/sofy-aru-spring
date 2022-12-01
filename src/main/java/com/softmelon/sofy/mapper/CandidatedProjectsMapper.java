package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.model.CandidatedProjects;

@Mapper(componentModel = "spring")
public interface CandidatedProjectsMapper extends IMapper<CandidatedProjects, CandidatedProjectsDTO> {

}
