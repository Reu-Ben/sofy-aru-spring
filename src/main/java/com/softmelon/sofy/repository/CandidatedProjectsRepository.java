package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.CandidatedProjects;

@Repository
public interface CandidatedProjectsRepository extends GenericRepository<CandidatedProjects> {

	public List<CandidatedProjects> findAllByCandidateId(Long candidateId);

	public CandidatedProjects findByProjectIdAndCandidateId(Long projectId, Long candidateId);

	public List<CandidatedProjects> findAllByProjectId(Long projectId);
}
