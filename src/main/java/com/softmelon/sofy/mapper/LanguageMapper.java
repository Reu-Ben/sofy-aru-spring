package com.softmelon.sofy.mapper;

import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.model.Language;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LanguageMapper extends IMapper<Language, LanguageDTO> {
}
