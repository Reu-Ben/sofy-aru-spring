package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;
import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Sector;

import java.util.Optional;

@Repository
public interface SectorRepository extends GenericRepository<Sector>{
    Optional<Sector> findByName(String name);
}
