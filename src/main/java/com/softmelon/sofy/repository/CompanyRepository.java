package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Company;

@Repository
public interface CompanyRepository extends GenericRepository<Company>{

	public Company findByProjectsId(Long id);
}
