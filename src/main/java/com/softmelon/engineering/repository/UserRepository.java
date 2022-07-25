package com.softmelon.engineering.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softmelon.engineering.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
