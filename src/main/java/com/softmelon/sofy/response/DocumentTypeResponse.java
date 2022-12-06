package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.DocumentTypeDTO;

import lombok.Data;

@Data
public class DocumentTypeResponse {
    
    private Long id;

    private String type;

    public DocumentTypeResponse(DocumentTypeDTO dTypeDTO) {
        id = dTypeDTO.getId();
        type = dTypeDTO.getType();
    }
}
