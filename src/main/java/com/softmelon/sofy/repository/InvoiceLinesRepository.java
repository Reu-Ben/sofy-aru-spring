package com.softmelon.sofy.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.InvoiceLines;

@Repository
public interface InvoiceLinesRepository extends GenericRepository<InvoiceLines> {

	Optional<List<InvoiceLines>> findAllByInvoiceId(Long id);

	List<InvoiceLines> findAllByInvoiceIdIn(List<Long> id);

}
