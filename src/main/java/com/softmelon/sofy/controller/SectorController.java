package com.softmelon.sofy.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.model.Sector;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.SectorService;

@RestController
@RequestMapping("/api/v1/sector")
@CrossOrigin("*")
public class SectorController extends AbstractController<SectorDTO, Sector, SectorService> {



}
