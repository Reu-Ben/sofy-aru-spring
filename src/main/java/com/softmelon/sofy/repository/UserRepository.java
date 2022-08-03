package com.softmelon.sofy.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.User;

@Repository
public interface UserRepository extends GenericRepository<User> {

	Optional<User> findByEmail(String email);

	Optional<User> findByResetPasswordToken(String token);
}
