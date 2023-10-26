package com.softmelon.sofy.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Company;

@Repository
public interface CompanyRepository extends GenericRepository<Company> {

	public Company findByProjectsId(Long id);

	public List<Company> findAllByBelongingListId(Long id);

	public Optional<List<Company>> findByName(String name);
}
