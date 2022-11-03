package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonBelonginListDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.PersonBelonginList;
import com.softmelon.sofy.request.CreateBelongingListRequest;
import com.softmelon.sofy.response.BelongingListResponseV1;
import com.softmelon.sofy.response.BelongingListResponseV2;

@Service
public class PersonBelonginListService extends PublicService<PersonBelonginList, PersonBelonginListDTO> {

	public List<BelongingListResponseV1> getCards() {
		return super.findAll().stream().map(bl -> new BelongingListResponseV1(bl)).collect(Collectors.toList());
	}

	public void createBL(CreateBelongingListRequest req) {
		PersonBelonginListDTO dto = new PersonBelonginListDTO();
		dto.setNotes(req.getNotes());
		dto.setType(req.getName());
		super.create(dto);
	}

	public void updateBl(CreateBelongingListRequest req, Long id) {
		PersonBelonginListDTO dto = super.read(id);
		dto.setNotes(req.getNotes());
		dto.setType(req.getName());
		super.update(dto);
	}

	public BelongingListResponseV1 findById(Long id) {
		return new BelongingListResponseV1(super.read(id));
	}

	public List<BelongingListResponseV2> findAllBelongingLists() {
		return super.findAll().stream().map(l -> new BelongingListResponseV2(l)).collect(Collectors.toList());
	}

}
