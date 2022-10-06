package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.SectorDTO;

import lombok.Data;

@Data
public class ListOfSectors {

	private Long id;

	private String name;

	public ListOfSectors(SectorDTO sector) {
		id = sector.getId();
		name = sector.getName();
	}
}
