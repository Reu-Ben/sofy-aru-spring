package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.model.Sector;

@Mapper(componentModel = "spring")
public interface SectorMapper extends IMapper<Sector, SectorDTO> {

}
