package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.PersonRefereeDetails;

@Repository
public interface PersonRefereeDetailsRepository extends GenericRepository<PersonRefereeDetails> {

	List<PersonRefereeDetails> findAllByPersonId(Long id);

	List<PersonRefereeDetails> findAllByCompanyId(Long id);

}
