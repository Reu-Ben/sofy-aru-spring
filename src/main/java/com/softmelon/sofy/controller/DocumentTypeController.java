package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateDocumentTypeRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.DocumentTypeService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/document-types")
public class DocumentTypeController {

    @Autowired
    private DocumentTypeService documentTypeService;

    // find all document types
    @GetMapping("/findAll")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(documentTypeService.findAllDocumentTypes());
    }

    // find document type by id
    @GetMapping("/findById/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") Long id){
        return ResponseEntity.status(HttpStatus.OK).body(documentTypeService.findDocumentTypeById(id));
    }

    // add document type
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody CreateDocumentTypeRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(documentTypeService.createDocumentType(request));
    }

    // update document type
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id , @RequestBody CreateDocumentTypeRequest request){
        documentTypeService.updateDocumentType(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
    }

    // delete document type
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        documentTypeService.deleteDocumentType(id);
        return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
    }
    
}
