package com.softmelon.sofy.restful.abstraction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.domain.dto.AbstractDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.response.CustomResponseBuilder;

public class AbstractController<DTO extends AbstractDTO, Model extends AuditModel, Service extends PublicService<Model, DTO>>
		implements ICrudController<DTO> {

	@Autowired
	protected Service service;

	@PostMapping("/create")
	@Override
	public ResponseEntity<?> create(@RequestBody DTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(service.create(dto));
	}

	@GetMapping("/{id}")
	@Override
	public ResponseEntity<?> read(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.read(id));
	}

	@PutMapping("/update")
	@Override
	public ResponseEntity<?> update(@RequestBody DTO dto) {
		return ResponseEntity.status(HttpStatus.OK).body(service.update(dto));
	}

	@DeleteMapping("/{id}")
	@Override
	public ResponseEntity<?> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(service.findAll());
	}
}