package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.DocumentTypeDTO;
import com.softmelon.sofy.model.DocumentType;

@Mapper(componentModel = "spring")
public interface DocumentTypeMapper extends IMapper<DocumentType, DocumentTypeDTO> {
    
}
