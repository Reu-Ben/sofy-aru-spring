package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreatePersonRequest;
import com.softmelon.sofy.request.CreatePersonTypeRequest;
import com.softmelon.sofy.request.GetPeopleByDateRangeRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.UpdatePersonRequest;
import com.softmelon.sofy.service.PersonService;
import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/persons")
@CrossOrigin("*")
public class PersonController {

	@Autowired
	private PersonService personService;

	@Autowired
	private ProjectService projectService;

	@GetMapping("/findAll")
	public ResponseEntity<?> readPersonByIdAndName() {
		return ResponseEntity.ok(personService.getAllPersonName());
	}

	@GetMapping("/findAll-candidates")
	public ResponseEntity<?> findAllPotentialCandidates() {
		return ResponseEntity.ok(personService.findCandidatesAsPerson());
	}

	@GetMapping("/findAll-clients")
	public ResponseEntity<?> getAllClients() {
		return ResponseEntity.ok(personService.getAllClients());
	}

	@GetMapping("/findAll-clients-with-active-projects")
	public ResponseEntity<?> getAllClientsWithActiveProjects() {
		return ResponseEntity.ok(personService.getAllClientsWithActiveProjects());
	}

	@GetMapping("/findAll-clients-with-projects")
	public ResponseEntity<?> getAllClientsProjects() {
		return ResponseEntity.ok(personService.getAllClientsProjects());
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findBYPersonId(id));
	}

	@PostMapping("/create")
	public ResponseEntity<?> createPerson(@RequestBody CreatePersonRequest request) {
		personService.createPerson(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> updatePerson(@PathVariable("id") Long id, @RequestBody UpdatePersonRequest request) {
		personService.updatePerson(request, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deltePerson(@PathVariable("id") Long id) {
		projectService.deletePtojectToPerson(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/personCards")
	public ResponseEntity<?> getAllPeople() {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findAllPeople());
	}

	@GetMapping("/personCards-v2")
	public ResponseEntity<?> getAllPeopleLight() {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findAllPeopleV1());
	}

	@GetMapping("/{id}/findProjects")
	public ResponseEntity<?> findProjectsByPersonId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findProjectsByPersonId(id));
	}

	@GetMapping("/belonging-lists")
	public ResponseEntity<?> getBelongingsLists() {
		return ResponseEntity.status(HttpStatus.OK).body(personService.getBelongingsLists());
	}

	@GetMapping("/findAllByPersonTypeId/{id}")
	public ResponseEntity<?> findAllByPersonTypeId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findAllByPersonTypeId(id));
	}

	@PostMapping("/filterByDate")
	public ResponseEntity<?> findAllByPersonTypeId(@RequestBody GetPeopleByDateRangeRequest req) {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findByDateRange(req));
	}

	@GetMapping("/findAllByBelongingListId/{id}")
	public ResponseEntity<?> findAllByBelongingListId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findAllByBelongingListId(id));
	}

	@PostMapping("/create-person-type")
	public ResponseEntity<?> createPersonType(@RequestBody CreatePersonTypeRequest req) {
		personService.createPersonType(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/update-person-type/{id}")
	public ResponseEntity<?> updatePersonType(@RequestBody CreatePersonTypeRequest req, @PathVariable("id") Long id) {
		personService.updatePersonType(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/birthday-reminders")
	public ResponseEntity<?> birthDayReminders() {
		return ResponseEntity.status(HttpStatus.OK).body(personService.findAllBirthDayActivePeople());
	}

	@GetMapping("/birthday-updateBirthDayissues")
	public ResponseEntity<?> updateBirthDayissues() {
		personService.updateBirthDayissues();
		return ResponseEntity.status(HttpStatus.OK).body("OK");
	}

}