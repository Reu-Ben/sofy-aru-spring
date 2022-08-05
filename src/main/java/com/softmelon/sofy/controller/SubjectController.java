package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.SubjectDTO;
import com.softmelon.sofy.model.Subject;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.SubjectService;

@RestController
@RequestMapping("/api/v1/subjects")
@CrossOrigin("*")
public class SubjectController extends AbstractController<SubjectDTO,Subject,SubjectService>{

}
