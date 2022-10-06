package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.model.Company;

@Mapper(componentModel = "spring")
public interface CompanyMapper extends IMapper<Company, CompanyDTO> {

}
