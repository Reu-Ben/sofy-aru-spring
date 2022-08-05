package com.softmelon.sofy.controller;

import com.softmelon.sofy.service.LanguageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/languages")
@CrossOrigin("*")
public class LanguageController {

    @Autowired
    private LanguageService languageService;

    @GetMapping("")
    public ResponseEntity<?> getAllLanguages() {
        return ResponseEntity.status(HttpStatus.OK).body(languageService.getLanguages());
    }
}
