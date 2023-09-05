package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceDTO;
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
		InvoiceDTO invoice = invoiceService.read(request.getInvoiceId());
		dto.setCost(request.getCost());
		dto.setInfo(request.getInfo());
		dto.setTimeLine(getAllByIds(request.getTimeLineIds()));
		dto.setInvoice(invoice);
		super.create(dto);

		/*
		 * if (invoice.getProject().getChargeType().equals(ProjectChargeTypeEnum.
		 * FORFAIT_PROGETTO)) { List<ProjectTimeLineDTO> lines =
		 * projectTimelineService.findAllByProjectId(invoice.getProject().getId()); for
		 * (ProjectTimeLineDTO line : lines) { line.setInvoiced(true); } }
		 */

		updateInvoiceCurrentValue(invoice);
	}

	private Float calculateInvoiceLines(List<InvoiceLinesDTO> lines) {
		Float total = 0F;
		for (InvoiceLinesDTO line : lines) {
			total += line.getCost();
		}
		return total;
	}

	private void updateInvoiceCurrentValue(InvoiceDTO invoice) {
		Optional<List<InvoiceLines>> lines = ((InvoiceLinesRepository) repository).findAllByInvoiceId(invoice.getId());
		if (!lines.isEmpty()) {
			invoice.setTotalInvoiced(calculateInvoiceLines(super.mapper.toDTO(lines.get())));
			invoiceService.update(invoice);
		}
	}

	public void updateInvoiceLine(CreateInvoiceLineRequest request, Long id) {
		InvoiceLinesDTO dto = super.read(id);
		InvoiceDTO invoice = invoiceService.read(request.getInvoiceId());
		setAllInvoicedDatatOfALSE(dto.getTimeLine());
		dto.setTimeLine(null);
		super.update(dto);
		dto.setCost(request.getCost());
		dto.setInfo(request.getInfo());
		dto.setTimeLine(getAllByIds(request.getTimeLineIds()));
		dto.setInvoice(invoice);
		super.update(dto);
		updateInvoiceCurrentValue(invoice);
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
		InvoiceDTO invoice = dto.getInvoice();
		dto.setTimeLine(null);
		super.update(dto);
		super.delete(dto);
		updateInvoiceCurrentValue(invoice);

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
