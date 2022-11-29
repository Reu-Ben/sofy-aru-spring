package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.TasksDTO;
import lombok.Data;

@Data
public class TasksListResponse {

    private Long id;

    private String activities;

    private boolean isDone;

    private final UserResponse user;

    public TasksListResponse(TasksDTO tasks) {
        user = new UserResponse(tasks.getUser());
        id = tasks.getId();
        //user.setName(tasksDTO.getUser().getName());
        //user.setSurname(tasksDTO.getUser().getSurname());
        activities = tasks.getActivities();
        isDone = tasks.isDone();
    }
    
}
