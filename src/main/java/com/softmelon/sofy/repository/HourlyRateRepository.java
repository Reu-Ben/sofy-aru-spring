package com.softmelon.sofy.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.HourlyRate;

@Repository
public interface HourlyRateRepository extends GenericRepository<HourlyRate> {

	Optional<HourlyRate> findByUserId(Long id);
}
