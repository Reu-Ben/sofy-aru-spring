package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.BusinessLineDTO;
import com.softmelon.sofy.dto.BusinessLineTypeDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.BusinessLine;
import com.softmelon.sofy.request.CreateChildBusinessLine;
import com.softmelon.sofy.request.UpdateBusinessLineParentRequest;
import com.softmelon.sofy.response.BusinessLinesChildResponse;
import com.softmelon.sofy.response.BusinessLinesChildResponseV2;

@Service
public class BusinessLineService extends PublicService<BusinessLine, BusinessLineDTO> {

	@Autowired
	private BusinessLineTypeService businessLineTypeService;

	public List<BusinessLinesChildResponse> findBusinessLinesV1() {
		return super.findAll().stream().sorted((obj1, obj2) -> obj1.getBusinessLine().compareTo(obj2.getBusinessLine()))
				.map(bLine -> new BusinessLinesChildResponse(bLine)).collect(Collectors.toList());
	}

	public List<BusinessLinesChildResponseV2> findBusinessLines() {
		List<BusinessLinesChildResponseV2> lines = new ArrayList<>();

		for (BusinessLineTypeDTO type : businessLineTypeService.findAll()) {

			for (BusinessLineDTO bl : type.getBusinessLine()) {
				lines.add(new BusinessLinesChildResponseV2(bl, type.getType()));
			}

		}

		return lines;
	}

	public void createChild(CreateChildBusinessLine req) {
		BusinessLineTypeDTO type = businessLineTypeService.read(req.getParentId());

		BusinessLineDTO dto = new BusinessLineDTO();
		dto.setBusinessLine(req.getType());
		type.getBusinessLine().add(dto);
		businessLineTypeService.update(type);
	}

	public void update(UpdateBusinessLineParentRequest req) {
		BusinessLineDTO type = super.read(req.getId());
		type.setBusinessLine(req.getName());
		super.update(type);
	}
}