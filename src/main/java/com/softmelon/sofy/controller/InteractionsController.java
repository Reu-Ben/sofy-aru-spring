package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.InteractionsDTO;
import com.softmelon.sofy.model.Interactions;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.InteractionsService;

@RestController
@RequestMapping("/api/v1/interactions")
@CrossOrigin("*")
public class InteractionsController extends AbstractController<InteractionsDTO, Interactions, InteractionsService >{

}
