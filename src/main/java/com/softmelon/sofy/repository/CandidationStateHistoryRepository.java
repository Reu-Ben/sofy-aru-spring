package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.CandidationStateHistory;

@Repository
public interface CandidationStateHistoryRepository extends GenericRepository<CandidationStateHistory> {

	List<CandidationStateHistory> findAllByCandidationId(Long id);
}
