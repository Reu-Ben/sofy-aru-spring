package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.BusinessLineTypeDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.BusinessLineType;
import com.softmelon.sofy.request.CreateBusinessLineParentRequest;
import com.softmelon.sofy.request.UpdateBusinessLineParentRequest;
import com.softmelon.sofy.response.BusinessLinesChildResponse;
import com.softmelon.sofy.response.BusinessLinesResponse;

@Service
public class BusinessLineTypeService extends PublicService<BusinessLineType, BusinessLineTypeDTO> {

	public List<BusinessLinesResponse> findBusinessLines() {
		return super.findAll().stream().sorted((obj1, obj2) -> obj1.getType().compareTo(obj2.getType()))
				.map(business -> new BusinessLinesResponse(business)).collect(Collectors.toList());
	}

	public List<BusinessLinesChildResponse> findBusinessLinesByParentId(Long id) {
		return super.read(id).getBusinessLine().stream().map(bL -> new BusinessLinesChildResponse(bL))
				.collect(Collectors.toList());
	}

	public void createParent(CreateBusinessLineParentRequest req) {
		BusinessLineTypeDTO dto = new BusinessLineTypeDTO();
		dto.setType(req.getType());
		super.create(dto);
	}

	public void updateParent(UpdateBusinessLineParentRequest req) {
		BusinessLineTypeDTO dto = super.read(req.getId());
		dto.setType(req.getName());
		super.create(dto);
	}

	public void deleteResource(Long id) {
		super.delete(id);
	}
}
