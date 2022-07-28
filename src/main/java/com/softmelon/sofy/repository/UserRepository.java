package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.service.GenericRepository;
import com.softmelon.sofy.model.User;

@Repository
public interface UserRepository extends GenericRepository<User> {

}
