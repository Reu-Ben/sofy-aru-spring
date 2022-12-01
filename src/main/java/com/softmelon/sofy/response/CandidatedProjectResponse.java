package com.softmelon.sofy.response;

import java.util.Arrays;
import java.util.List;
import com.softmelon.sofy.dto.CandidatedProjectsDTO;

import lombok.Data;

@Data
public class CandidatedProjectResponse {
    
    private Long id;

    private String date;

    private String notes;

    private List<CandidationStateResponse> state;

    public CandidatedProjectResponse(CandidatedProjectsDTO projectsDTO){
        this.id = projectsDTO.getId();
        this.date = projectsDTO.getDate().toString();
        this.notes = projectsDTO.getNotes();
        this.state = Arrays.asList(new CandidationStateResponse(projectsDTO.getState()));
    }
}
