package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.RelationshipDTO;
import com.softmelon.sofy.model.Relationship;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.RelationshipService;

@RestController
@RequestMapping("/api/v1/relationships")
public class RelationshipController extends AbstractController<RelationshipDTO, Relationship, RelationshipService>{

}
