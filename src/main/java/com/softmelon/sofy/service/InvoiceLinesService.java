package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.InvoiceLines;
import com.softmelon.sofy.repository.InvoiceLinesRepository;
import com.softmelon.sofy.request.CreateInvoiceLineRequest;
import com.softmelon.sofy.response.ReadInvoiceLineResponse;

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

	public void updateInvoiceLine(CreateInvoiceLineRequest request, Long id) {
		InvoiceLinesDTO dto = super.read(id);
		setAllInvoicedDatatOfALSE(dto.getTimeLine());

		dto.setTimeLine(null);
		super.update(dto);

		dto.setCost(request.getCost());
		dto.setDiscount(request.getDiscount());
		dto.setInfo(request.getInfo());
		dto.setTimeLine(getAllByIds(request.getTimeLineIds()));
		dto.setDiscountType(request.getDiscountType());
		dto.setInvoice(invoiceService.read(request.getInvoiceId()));
		super.update(dto);
	}

	private void setAllInvoicedDatatOfALSE(List<ProjectTimeLineDTO> timeLine) {
		timeLine.forEach(t -> {
			t.setInvoiced(false);
			projectTimelineService.update(t);
		});
	}

	public ReadInvoiceLineResponse readLine(Long id) {
		return new ReadInvoiceLineResponse(super.read(id));
	}

	public void delete(Long id) {
		InvoiceLinesDTO dto = super.read(id);
		setAllInvoicedDatatOfALSE(dto.getTimeLine());
		dto.setTimeLine(null);
		super.update(dto);
		super.delete(dto);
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

	public List<InvoiceLinesDTO> findAllByInvoiceId(Long id) {
		Optional<List<InvoiceLines>> lines = ((InvoiceLinesRepository) repository).findAllByInvoiceId(id);
		if (lines.isPresent()) {
			return super.mapper.toDTO(lines.get());
		} else {
			return null;
		}

	}
}
