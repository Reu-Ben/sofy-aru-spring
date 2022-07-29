package com.softmelon.sofy.generics.repository;

 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.transaction.annotation.Transactional;

import com.softmelon.sofy.domain.AbstractModel;

@NoRepositoryBean
@Transactional(readOnly = false)
public interface GenericRepository<Entity extends AbstractModel> extends JpaRepository<Entity, Long> {

}
