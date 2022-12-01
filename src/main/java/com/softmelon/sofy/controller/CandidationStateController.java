package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateCandidationStateRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.CandidationStateService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/candidation-states")
public class CandidationStateController {
    
    @Autowired
    CandidationStateService cService;

    // Get all states
    @GetMapping(value="/findAll")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(cService.findAllStates());
    }

    // Create a state
    @PostMapping(value="/create")
    public ResponseEntity<?> createState(@RequestBody CreateCandidationStateRequest request){
        cService.createCandidationState(request);
        return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
    }
    
}
