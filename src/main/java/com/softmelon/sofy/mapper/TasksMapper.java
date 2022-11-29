package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.TasksDTO;
import com.softmelon.sofy.model.Tasks;

@Mapper(componentModel = "spring")
public interface TasksMapper extends IMapper<Tasks, TasksDTO> {
    
}
