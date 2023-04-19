package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.SectorDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Sector;
import com.softmelon.sofy.request.CreateSectorRequest;
import com.softmelon.sofy.response.ListOfSectors;

@Service
public class SectorService extends PublicService<Sector, SectorDTO> {

	public List<ListOfSectors> getSectors() {
		return super.findAll().stream().sorted((val, val1) -> val.getName().compareTo(val1.getName()))
				.map(sector -> new ListOfSectors(sector)).collect(Collectors.toList());
	}

	public void createSector(CreateSectorRequest req) {
		SectorDTO sector = new SectorDTO();
		sector.setName(req.getSector());
		super.create(sector);
	}

	public void update(CreateSectorRequest req, Long id) {
		SectorDTO sector = super.read(id);
		sector.setName(req.getSector());
		super.update(sector);
	}
}
