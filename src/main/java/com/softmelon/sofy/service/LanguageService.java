package com.softmelon.sofy.service;

import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.LanguageMapper;
import com.softmelon.sofy.model.Language;
import com.softmelon.sofy.repository.LanguageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LanguageService extends PublicService<Language, LanguageDTO> {

    @Autowired
    private LanguageRepository languageRepository;

    @Autowired
    private LanguageMapper languageMapper;

    public List<LanguageDTO> getLanguages() {
        return super.findAll();
    }
}
