package com.softmelon.sofy.service;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Invoice;
import com.softmelon.sofy.repository.InvoiceRepository;
import com.softmelon.sofy.request.CreateInvoiceRequest;
import com.softmelon.sofy.response.InvoiceCardsResponse;
import com.softmelon.sofy.response.InvoiceDocResponse;
import com.softmelon.sofy.response.InvoiceLineResponse;
import com.softmelon.sofy.response.InvoiceResponse;
import com.softmelon.sofy.response.ReadProjectTimeLineResponse;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;

@Service
public class InvoiceService extends PublicService<Invoice, InvoiceDTO> {

	@Autowired
	private PaymentTermsService paymentTermsService;

	@Autowired
	private PersonService personService;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private ProjectService projectService;

	@Autowired
	private DocumentTypeService documentTypeService;

	@Autowired
	private TeamMemberService teamMemberService;

	@Autowired
	private InvoiceGenerationService invoiceDoc;

	private String generateInvoiceId() {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String uId = formatter.format(date).split("/")[2] + formatter.format(date).split("/")[1];
		return String.format(Locale.getDefault(), uId + "-" + "%04d", super.findAll().size() + 1);
	}

	public void save(CreateInvoiceRequest req) {
		final InvoiceDTO invoice = new InvoiceDTO();
		invoice.setDiscountType(req.getDiscountType());
		invoice.setDiscount(req.getDiscount());
		invoice.setClientReferee(req.getClientReferee());
		invoice.setDocumentDate(req.getDocumentDate());
		invoice.setFooterNotes(req.getFooterNotes());
		invoice.setExpiryDate(req.getExpiryDate());

		if (req.getPaymentTermsId() != null) {
			invoice.setPaymentTerms(paymentTermsService.read(req.getPaymentTermsId()));
		}

		if (req.getDocTypeId() != null) {
			invoice.setDocType(documentTypeService.read(req.getDocTypeId()));
		}
		if (req.getProjectId() != null) {
			invoice.setProject(projectService.read(req.getProjectId()));
		}

		invoice.setUId(this.generateInvoiceId());
		invoice.setPaymentDate(req.getPaymentDate());
		invoice.setIsPaid(req.getIsPaid());
		invoice.setInternalNotes(req.getIntermediateClient());
		invoice.setIva7_percent(req.getIva7_percent());
		invoice.setIntermediateClient(req.getIntermediateClient());

		invoice.setObject(req.getObject());
		super.create(invoice);
	}

	public void update(CreateInvoiceRequest req, Long id) {
		final InvoiceDTO invoice = super.read(id);
		invoice.setClientReferee(req.getClientReferee());
		invoice.setDocumentDate(req.getDocumentDate());
		invoice.setFooterNotes(req.getFooterNotes());
		invoice.setExpiryDate(req.getExpiryDate());
		invoice.setPaymentTerms(paymentTermsService.read(req.getPaymentTermsId()));
		invoice.setDocType(documentTypeService.read(req.getDocTypeId()));
		invoice.setProject(projectService.read(req.getProjectId()));
		invoice.setPaymentDate(req.getPaymentDate());
		invoice.setIsPaid(req.getIsPaid());
		invoice.setDiscountType(req.getDiscountType());
		invoice.setDiscount(req.getDiscount());
		invoice.setIva7_percent(req.getIva7_percent());
		invoice.setIntermediateClient(req.getIntermediateClient());
		invoice.setObject(req.getObject());
		invoice.setInternalNotes(req.getInternalNotes());
		super.update(invoice);
	}

	public InvoiceResponse getInvoiceById(Long id, List<InvoiceLineResponse> lines,
			List<ReadProjectTimeLineResponse> timeLines) {

		return new InvoiceResponse(super.read(id), lines, timeLines);
	}

	public File generateInvoiceDoc(Long id) throws IOException, URISyntaxException {
		InvoiceDocResponse response = null;
		InvoiceDTO dto = super.read(id);

		List<TeamMemberDTO> teamMembers = teamMemberService.findAllByProjectId(dto.getProject().getId());

		if (dto.getProject().getOwnerType().equals(ProjectOwnerTypeEnum.COMPANY)) {
			CompanyDTO company = companyService.findByProjectId(dto.getProject().getId());
			response = new InvoiceDocResponse(dto, company, teamMembers);
		}
		if (dto.getProject().getOwnerType().equals(ProjectOwnerTypeEnum.PRIVATE)) {

			PersonDTO person = personService.findByProjectId(dto.getProject().getId());

			response = new InvoiceDocResponse(dto, person, teamMembers);
		}
		return invoiceDoc.getInvoice(response);
	}

	public List<InvoiceDTO> findAllByProjectId(Long id) {
		return super.mapper.toDTO(((InvoiceRepository) repository).findAllByProjectId(id));
	}

	public List<InvoiceCardsResponse> findAllCards() {

		List<InvoiceCardsResponse> invoiceCards = super.findAll().stream().map(t -> new InvoiceCardsResponse(t))
				.sorted((val, val1) -> val1.getUniqueId().compareTo(val.getUniqueId())).collect(Collectors.toList());

		List<Long> projectIds = invoiceCards.stream().map(iC -> iC.getProjectId()).collect(Collectors.toList());

		List<TeamMemberDTO> teamMembers = teamMemberService.findAllByProjectIds(projectIds);

		invoiceCards.forEach(invoices -> {
			teamMembers.forEach(teamMember -> {

				if (invoices.getProjectId().equals(teamMember.getProject().getId())) {
					invoices.setTeam(teamMember);
				}
			});
		});

		return invoiceCards;

	}
}
