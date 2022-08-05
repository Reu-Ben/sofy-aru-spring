package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.model.Language;

@Mapper(componentModel = "spring")
public interface LanguageMapper extends IMapper<Language, LanguageDTO> {
}
