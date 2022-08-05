package com.softmelon.sofy.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.UserInformation;

@Repository
public interface UserInformationRepository extends GenericRepository<UserInformation> {

	public Optional<UserInformation> findByUserId(Long userId);
}
