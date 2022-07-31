package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.model.Sector;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.SectorService;

@RestController
@RequestMapping("/api/v1/sector")
public class SectorController extends AbstractController<SectorDTO, Sector, SectorService> {

	@GetMapping("/test")
	public void test() {
		System.out.println(super.service.testing());
	}

}
