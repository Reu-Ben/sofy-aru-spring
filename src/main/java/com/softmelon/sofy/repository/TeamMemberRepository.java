package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.TeamMember;

@Repository
public interface TeamMemberRepository extends GenericRepository<TeamMember> {

}
