package com.softmelon.engineering.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.softmelon.engineering.model.AbstractModel;

@Repository
public interface AbstractRepository<T extends AbstractModel, Entity> extends JpaRepository<T, Entity> {

}
