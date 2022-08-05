package com.softmelon.sofy.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Country;

@Repository
public interface CountryRepository extends GenericRepository<Country> {
	
	Optional<Country> findByName(String name);

	Optional<Country> findByCode(String code);
	
}
