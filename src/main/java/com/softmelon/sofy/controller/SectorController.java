package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.SectorService;

@RestController
@RequestMapping("/api/v1/sector")
public class SectorController {
	
	@Autowired
	private SectorService sectorService;
	
	@PostMapping()
	public ResponseEntity<?> createSector(@RequestBody SectorDTO sectorDTO){
		return ResponseEntity.status(HttpStatus.CREATED).body(sectorService.create(sectorDTO));
	}
	
	@PutMapping()
	public ResponseEntity<?> updateSector(@RequestBody SectorDTO sectorDTO){
		return ResponseEntity.status(HttpStatus.OK).body(sectorService.update(sectorDTO));
	}
	
	@GetMapping("/{sectorId}")
	public ResponseEntity<?> findById(@PathVariable("sectorId") Long sectorId) {
		return ResponseEntity.status(HttpStatus.OK).body(sectorService.read(sectorId));
	}
	
	@GetMapping()
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(sectorService.findAll());
	}
	
	@DeleteMapping()
	public ResponseEntity<?> deleteSector(@PathVariable("sectorId") Long sectorId) {
		sectorService.delete(sectorId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}
