package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.DocumentTypeDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.DocumentType;
import com.softmelon.sofy.request.CreateDocumentTypeRequest;
import com.softmelon.sofy.response.DocumentTypeResponse;

@Service
public class DocumentTypeService extends PublicService<DocumentType, DocumentTypeDTO> {

    // Get all DocumentTypes
    public List<DocumentTypeResponse> findAllDocumentTypes() {
        return super.findAll().stream().map(dTypes -> new DocumentTypeResponse(dTypes)).collect(Collectors.toList());
    }

    // Get DocumentType by id
    public DocumentTypeResponse findDocumentTypeById(Long id) {
        return new DocumentTypeResponse(super.read(id));
    }

    // Create a DocumentType
    public DocumentTypeResponse createDocumentType(CreateDocumentTypeRequest request) {
        DocumentTypeDTO documentType = new DocumentTypeDTO();
        documentType.setType(request.getType());
        super.create(documentType);
        return new DocumentTypeResponse(documentType);
    }

    // Update a DocumentType
    public void updateDocumentType(Long id, CreateDocumentTypeRequest request) {
        DocumentTypeDTO documentType = super.read(id);
        documentType.setType(request.getType());
        super.update(documentType);
    }

    // Delete a DocumentType
    public void deleteDocumentType(Long id) {
        super.delete(id);
    }
    
}
