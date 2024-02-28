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

import com.softmelon.sofy.request.CreateBelongingListRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.scheduler.Schedule;
import com.softmelon.sofy.service.PersonBelonginListService;

@RestController
@RequestMapping("/api/v1/belonging-list")
@CrossOrigin("*")
public class BelongingListController {

	@Autowired
	private PersonBelonginListService service;
	
	@Autowired
	private Schedule schedule;

	@GetMapping("/cards")
	public ResponseEntity<?> popultateCards() {
		return ResponseEntity.status(HttpStatus.OK).body(service.getCards());
	}

	@PostMapping("/create")
	public ResponseEntity<?> createBelongingList(@RequestBody CreateBelongingListRequest req) {
		service.createBL(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("Status", true));
	}

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(service.findAllBelongingLists());
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> cupdateBelongingList(@RequestBody CreateBelongingListRequest req,
			@PathVariable("id") Long id) {
		service.updateBl(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("Status", true));
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.findById(id));
	}

	@GetMapping("/findByIdfindPeopleByBelongingListId/{id}")
	public ResponseEntity<?> findAllPeopleByBelongingListId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.findById(id));
	}
	
	@GetMapping("/b-d")
	public ResponseEntity<?> fbd() {
		schedule.cronJobSch();
		return ResponseEntity.status(HttpStatus.OK).body("Bid");
	}

}
