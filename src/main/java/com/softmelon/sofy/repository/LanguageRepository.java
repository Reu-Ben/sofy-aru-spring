package com.softmelon.sofy.repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Language;
import com.softmelon.sofy.model.User;
import org.springframework.stereotype.Repository;

@Repository
public interface LanguageRepository extends GenericRepository<Language>  {
}
