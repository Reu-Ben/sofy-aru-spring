package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.TeamMember;

@Repository
public interface TeamMemberRepository extends GenericRepository<TeamMember> {

	List<TeamMember> findAllByProjectId(Long id);

	TeamMember findByMemberIdAndProjectId(Long memberId, Long project);

	List<TeamMember> findAllByProjectIdIn(List<Long> id);

}
