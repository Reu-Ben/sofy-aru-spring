package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Person;

@Repository
public interface PersonRepository extends GenericRepository<Person> {

	Person findByProjectsId(Long id);
}
