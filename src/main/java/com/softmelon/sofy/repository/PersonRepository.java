package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Person;

@Repository
public interface PersonRepository extends GenericRepository<Person> {

	Person findByProjectsId(Long id);

	List<Person> findAllBycandidatedProjectsId(Long id);

	List<Person> findAllByTypeId(Long id);

	List<Person> findAllByBelongingListId(Long id);

}
