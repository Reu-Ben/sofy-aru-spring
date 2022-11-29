package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.TasksDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Tasks;
import com.softmelon.sofy.repository.TasksRepository;
import com.softmelon.sofy.request.CreateTasksRequest;
import com.softmelon.sofy.response.TasksListResponse;

@Service
public class TasksService extends PublicService<Tasks, TasksDTO> {

	// Get all tasks
	public List<TasksListResponse> findAllTasks() {
		return super.findAll().stream().map(tasks -> new TasksListResponse(tasks)).collect(Collectors.toList());
	}

	// Get all tasks under a specific user id
	public List<TasksListResponse> findAllTasksByUserId(Long userId) {
		return ((TasksRepository) repository).findAllByUserId(userId).stream()
				.map(tasks -> new TasksListResponse(super.mapper.toDTO(tasks))).collect(Collectors.toList());
	}

	// Create a task
	public TasksListResponse createTask(CreateTasksRequest request, UserDTO user) {
		TasksDTO task = new TasksDTO();
		task.setUser(user);
		task.setActivities(request.getActivities());
		task.setDone(false);
		return new TasksListResponse(super.create(task));
	}

	// Update a task
	public void changeState(Long id) {
		TasksDTO task = super.read(id);
		boolean checkState = task.isDone() ? false : true;
		task.setDone(checkState);
		super.update(task);
	}

	// Delete a task
	public void deleteTask(Long id) {
		super.delete(id);
	}

	public void endAllTasks(Long userId) {
		((TasksRepository) repository).findAllByUserId(userId).forEach(task -> {
			task.setDone(true);
			super.update(super.mapper.toDTO(task));
		});
	}

}
