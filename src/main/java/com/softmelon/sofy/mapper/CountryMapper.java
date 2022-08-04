package com.softmelon.sofy.mapper;

import com.softmelon.sofy.dto.CountryDTO;
import com.softmelon.sofy.model.Country;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper extends IMapper<Country, CountryDTO> {
}
