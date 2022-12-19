package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.InvoiceLines;
import com.softmelon.sofy.request.CreateInvoiceLineRequest;

@Service
public class InvoiceLinesService extends PublicService<InvoiceLines, InvoiceLinesDTO> {

	@Autowired
	private ProjectTimelineService projectTimelineService;

	@Autowired
	private InvoiceService invoiceService;

	public void createInvoiceLine(CreateInvoiceLineRequest request) {
		InvoiceLinesDTO dto = new InvoiceLinesDTO();
		dto.setCost(request.getCost());
		dto.setDiscount(request.getDiscount());
		dto.setInfo(request.getInfo());
		dto.setTimeLine(getAllByIds(request.getTimeLineIds()));
		dto.setDiscountType(request.getDiscountType());
		dto.setInvoice(invoiceService.read(request.getInvoiceId()));
		super.create(dto);
	}

	private List<ProjectTimeLineDTO> getAllByIds(List<Long> ids) {
		List<ProjectTimeLineDTO> timeLines = new ArrayList<>();
		ids.forEach(id -> {
			ProjectTimeLineDTO dto = projectTimelineService.read(id);
			dto.setInvoiced(true);
			projectTimelineService.update(dto);
			timeLines.add(dto);
		});
		return timeLines;
	}
}
