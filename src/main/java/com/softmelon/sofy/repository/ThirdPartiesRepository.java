package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.ThirdParty;

@Repository
public interface ThirdPartiesRepository extends GenericRepository<ThirdParty> {

	List<ThirdParty> findAllByProjectId(Long projectId);
}
