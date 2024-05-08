package com.softmelon.sofy.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.softmelon.sofy.exceptions.FileUploadFailedException;
import com.softmelon.sofy.request.CreateProjectRequest;
import com.softmelon.sofy.request.CreateProjectTeamMembersRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.ProjectCreatedResponse;
import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
@CrossOrigin("*")
public class ProjectController {

	@Autowired
	private ProjectService projectService;
	
	
	@GetMapping("/update-teams")
	public ResponseEntity<?> updateTeams(){
		projectService.updateTeams();
		return ResponseEntity.status(HttpStatus.OK).build();
	}

	@PostMapping("/create")
	public ResponseEntity<?> createProject(@RequestBody CreateProjectRequest request) throws Exception {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ProjectCreatedResponse(projectService.createProject(request)));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateProject(@RequestBody CreateProjectRequest request, @PathVariable("id") Long id)
			throws Exception {

		projectService.updateProject(request, id);
		return ResponseEntity.status(HttpStatus.CREATED).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/list-of-projects")
	public ResponseEntity<?> findAllProjectsList() {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getListOfprojects());
	}

	@GetMapping("/find-company-projects/{id}")
	public ResponseEntity<?> findCompanyProjectsById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getCompanyProjects(id));
	}

	@GetMapping("/find-person-projects/{id}")
	public ResponseEntity<?> findPersonProject(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getPersonProjectsById(id));
	}

	@GetMapping("/findAll-project-cards")
	public ResponseEntity<?> getProjectCards() {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectCards());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.findByProjectId(id));
	}

	@PutMapping("/updateProject-state/{projectId}")
	public ResponseEntity<?> updateProjectState(@PathVariable("projectId") Long projectId) {
		projectService.updateProjectState(projectId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/active")
	public ResponseEntity<?> activeProjects() {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectByIsActive(true));
	}

	@GetMapping("/not-active")
	public ResponseEntity<?> nonActiveProjects() {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectByIsActive(false));
	}

	@PostMapping("/project-candidates/{projectId}")
	public ResponseEntity<?> createCandidates(@PathVariable("projectId") Long projectId,
			@RequestBody CreateProjectTeamMembersRequest request) {
		projectService.createProjectCandidates(projectId, request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/project-candidates/{projectId}")
	public ResponseEntity<?> getProjectCandidates(@PathVariable("projectId") Long projectId) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectCandidates(projectId));
	}

	@DeleteMapping("/project-candidates/{projectId}/{candidateId}")
	public ResponseEntity<?> getProjectCandidates(@PathVariable("projectId") Long projectId,
			@PathVariable("candidateId") Long candidateId) {
		projectService.removeCandidateFromAProject(projectId, candidateId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@DeleteMapping("/{projectId}")
	public ResponseEntity<?> deleteProject(@PathVariable("projectId") Long projectId) {
		projectService.deleteProject(projectId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/uploadProjectFile/{id}")
	public ResponseEntity<?> uploadProjectFile(@PathVariable("id") Long id,
			@RequestParam("file") List<MultipartFile> file) throws FileUploadFailedException {
		projectService.uploadProjectFiles(file, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/business-line-activities/{projectId}")
	public ResponseEntity<?> getProjectBusinessLinesByActivitiyType(@PathVariable("projectId") Long projectId) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectActivities(projectId));
	}

	@GetMapping("/project-costs/{projectId}")
	public ResponseEntity<?> getComplesiveProjectDetails(@PathVariable("projectId") Long projectId) {
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectCost(projectId));
	}
}