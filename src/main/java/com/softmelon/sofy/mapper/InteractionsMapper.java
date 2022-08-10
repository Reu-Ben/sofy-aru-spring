package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.InteractionsDTO;
import com.softmelon.sofy.model.Interaction;

@Mapper(componentModel = "spring")
public interface InteractionsMapper extends IMapper<Interaction, InteractionsDTO>{

}
