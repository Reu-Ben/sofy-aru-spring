package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.ProjectTimeLine;

@Repository
public interface ProjectTimeLineRepository extends GenericRepository<ProjectTimeLine> {

	public List<ProjectTimeLine> findAllByProjectId(Long id);

	public List<ProjectTimeLine> findAllByCollaboratorId(Long id);

	public List<ProjectTimeLine> findAllByCollaboratorIdAndProjectId(Long collaboratorId, Long projectId);

}