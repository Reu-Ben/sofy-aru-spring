package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.SubjectDTO;
import com.softmelon.sofy.model.Subject;

@Mapper(componentModel = "spring")
public interface SubjectMapper extends IMapper<Subject, SubjectDTO>{

}
