package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class TasksDTO extends AuditDTO {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String activities;

    private boolean isDone;

    private UserDTO user;
    
}
