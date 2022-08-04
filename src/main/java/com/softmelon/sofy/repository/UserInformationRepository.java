package com.softmelon.sofy.repository;

import javax.persistence.Entity;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.UserInformation;

@Entity
public interface UserInformationRepository extends GenericRepository<UserInformation> {

}
