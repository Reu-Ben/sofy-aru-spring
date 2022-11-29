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

import com.softmelon.sofy.request.CreateTasksRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.TasksService;
import com.softmelon.sofy.service.UserService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/tasks")
public class TasksController {

	@Autowired
	private TasksService tasksService;

	@Autowired
	private UserService userService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(tasksService.findAllTasks());
	}

	@GetMapping("/findAll-by-UserId/{userId}")
	public ResponseEntity<?> findAllByUserId(@PathVariable("userId") Long userId) {
		return ResponseEntity.status(HttpStatus.OK).body(tasksService.findAllTasksByUserId(userId));
	}

	@PostMapping("/create/{userId}")
	public ResponseEntity<?> createTask(@PathVariable("userId") Long userId, @RequestBody CreateTasksRequest request) {
		return ResponseEntity.status(HttpStatus.OK).body(tasksService.createTask(request, userService.read(userId)));
	}

	@PostMapping("/endAllTasks/{userId}")
	public ResponseEntity<?> endAllTasks(@PathVariable("userId") Long userId) {
		tasksService.endAllTasks(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PutMapping("/toggle-state/{taskId}")
	public ResponseEntity<?> toggleTaskState(@PathVariable("taskId") Long taskId) {
		tasksService.changeState(taskId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@DeleteMapping("delete/{taskId}")
	public ResponseEntity<?> deleteTask(@PathVariable("taskId") Long taskId) {
		tasksService.deleteTask(taskId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}
