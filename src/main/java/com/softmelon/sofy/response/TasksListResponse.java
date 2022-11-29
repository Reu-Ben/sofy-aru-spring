package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.TasksDTO;
import lombok.Data;

@Data
public class TasksListResponse {

    private Long id;

    private String activities;

    private boolean isDone;

    private final UserResponse user;

    public TasksListResponse(TasksDTO tasksDTO) {
        user = new UserResponse(tasksDTO.getUser());
        id = tasksDTO.getId();
        //user.setName(tasksDTO.getUser().getName());
        //user.setSurname(tasksDTO.getUser().getSurname());
        activities = tasksDTO.getActivities();
        isDone = tasksDTO.isDone();
    }
    
}
