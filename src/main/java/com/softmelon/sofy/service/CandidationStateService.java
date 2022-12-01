package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CandidationStateDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.CandidationState;
import com.softmelon.sofy.request.CreateCandidationStateRequest;
import com.softmelon.sofy.response.CandidationStateResponse;

@Service
public class CandidationStateService extends PublicService<CandidationState, CandidationStateDTO> {

    // Create a CandidationState
    public void createCandidationState(CreateCandidationStateRequest state){
        CandidationStateDTO candidationState = new CandidationStateDTO();
        candidationState.setState(state.getState());
        super.create(candidationState);
    }

    // Return all CandidationStates
    public List<CandidationStateResponse> findAllStates(){
        return super.findAll().stream().map(cstate -> new CandidationStateResponse(cstate)).collect(Collectors.toList());
    }

}

