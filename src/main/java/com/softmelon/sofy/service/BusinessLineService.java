package com.softmelon.sofy.service;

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

@Service
public class BusinessLineService extends PublicService<BusinessLine, BusinessLineDTO> {

	@Autowired
	private BusinessLineTypeService businessLineTypeService;

	public List<BusinessLinesChildResponse> findBusinessLines() {
		return super.findAll().stream().sorted((obj1, obj2) -> obj1.getBusinessLine().compareTo(obj2.getBusinessLine()))
				.map(bLine -> new BusinessLinesChildResponse(bLine)).collect(Collectors.toList());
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