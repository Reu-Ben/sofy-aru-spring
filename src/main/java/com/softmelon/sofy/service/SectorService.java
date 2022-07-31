package com.softmelon.sofy.service;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Sector;

@Service
public class SectorService extends PublicService<Sector,SectorDTO>{

	public String testing() {
		return "Ciao sono un service";
	}
}
