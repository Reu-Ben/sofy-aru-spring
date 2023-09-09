package com.softmelon.sofy.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.Invoice;

@Repository
public interface InvoiceRepository extends GenericRepository<Invoice> {

	List<Invoice> findAllByProjectId(Long id);

	List<Invoice> findAllByProjectIdIn(List<Long> id);

}
