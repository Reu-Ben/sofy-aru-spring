package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateSectorRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.SectorService;

@RestController
@RequestMapping("/api/v1/sectors")
@CrossOrigin("*")
public class SectorsController {

	@Autowired
	private SectorService sectorService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAllSectors() {
		return ResponseEntity.status(HttpStatus.OK).body(sectorService.getSectors());
	}

	@PostMapping("/create")
	public ResponseEntity<?> createSector(@RequestBody CreateSectorRequest req) {
		sectorService.createSector(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@RequestBody CreateSectorRequest req, @PathVariable("id") Long id) {
		sectorService.update(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}
