package com.softmelon.sofy.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.User;

@Repository
public interface UserRepository extends GenericRepository<User> {

	Optional<User> findByEmail(String email);

	Optional<User> findByResetPasswordToken(String token);

	@Query("SELECT u FROM User u WHERE CONCAT(u.name, ' ',u.surname , ' ', u.email, ' ') LIKE %?1%")
	Page<User> findUserQuery(String query, Pageable pageable);

	Optional<User> findByOtp(String otp);

}
