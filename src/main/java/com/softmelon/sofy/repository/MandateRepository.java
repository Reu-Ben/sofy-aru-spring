package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Mandate;

@Repository
public interface MandateRepository extends GenericRepository<Mandate> {

}
