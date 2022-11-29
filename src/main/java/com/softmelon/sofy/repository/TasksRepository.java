package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Tasks;

@Repository
public interface TasksRepository extends GenericRepository<Tasks>{
    
    public List<Tasks> findAllByUserId(Long id);
}
