package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.CandidateDTO;
import com.softmelon.sofy.model.Candidate;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.CandidateService;

@RestController
@RequestMapping("/api/v1/candidates")
@CrossOrigin("*")
public class CandidateController extends AbstractController<CandidateDTO, Candidate, CandidateService>{

}
