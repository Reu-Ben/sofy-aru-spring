package com.softmelon.sofy.repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.UserInformation;
import org.springframework.stereotype.Repository;

@Repository
public interface UserInformationRepository extends GenericRepository<UserInformation> {

}
