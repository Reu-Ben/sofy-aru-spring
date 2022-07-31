package com.softmelon.sofy.restful.abstraction;

import org.springframework.http.ResponseEntity;

import com.softmelon.sofy.domain.dto.AbstractDTO;

public interface ICrudController<DTO extends AbstractDTO>{

	public ResponseEntity<?> create(DTO dto);
	
	public ResponseEntity<?> read(Long id);
	
	public ResponseEntity<?> update(DTO dto);
	
	public ResponseEntity<?> delete(Long id);
}
