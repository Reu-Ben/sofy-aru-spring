package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class UpdateCandidationStateRequest {
    
    private Long id;

    private String state;
}
