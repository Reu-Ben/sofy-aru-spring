package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateTasksRequest {
    
    private String activities;

    private boolean isDone;
}
