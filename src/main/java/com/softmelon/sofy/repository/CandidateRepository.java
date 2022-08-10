package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Candidate;
@Repository
public interface CandidateRepository  extends GenericRepository<Candidate>{
	 
}
