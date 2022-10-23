package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.model.ProjectTimeLine;

@Mapper(componentModel = "spring")
public interface ProjectTimeLineMapper extends IMapper<ProjectTimeLine, ProjectTimeLineDTO> {

}
