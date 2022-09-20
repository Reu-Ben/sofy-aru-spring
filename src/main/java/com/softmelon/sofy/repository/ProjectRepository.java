package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Project;

@Repository
public interface ProjectRepository extends GenericRepository<Project>{

	public List<Project> findAllByProjectManagerId(Long userId);
	
	public List<Project> findAllByIsActive(Boolean isActive);

}
