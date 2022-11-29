package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.TasksDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Tasks;
import com.softmelon.sofy.request.CreateTasksRequest;
import com.softmelon.sofy.response.TasksListResponse;

@Service
public class TasksService extends PublicService<Tasks, TasksDTO> {

    // Get all tasks
    public List<TasksListResponse> findAllTasks(){
        return super.findAll().stream().map(tasks -> new TasksListResponse(tasks)).collect(Collectors.toList());
    }

    // Create a task
    public void createTask(CreateTasksRequest request, UserDTO user){
        TasksDTO task = new TasksDTO();
        task.setUser(user);
        task.setActivities(request.getActivities());
        task.setDone(request.isDone());
        super.create(task);
    }
    
}
