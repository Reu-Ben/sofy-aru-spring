package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.UserInformation;

@Repository
public interface UserInformationRepository extends GenericRepository<UserInformation> {

	public UserInformation findByUserId(Long userId);
}
