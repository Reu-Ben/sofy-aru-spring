package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.model.Project;

@Mapper(componentModel = "spring")
public interface ProjectMapper extends IMapper<Project, ProjectDTO>{

}
