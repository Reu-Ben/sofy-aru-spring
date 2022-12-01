package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CandidationStateDTO;

import lombok.Data;

@Data
public class CandidationStateResponse {

    private Long id;
    private String state;

    public CandidationStateResponse(CandidationStateDTO cDto) {
        this.id = cDto.getId();
        this.state = cDto.getState();
    }
}
