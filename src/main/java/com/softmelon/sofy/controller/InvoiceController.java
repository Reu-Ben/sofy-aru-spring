package com.softmelon.sofy.controller;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.request.CreateInvoiceRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.InvoiceLineResponse;
import com.softmelon.sofy.response.ReadProjectTimeLineResponse;
import com.softmelon.sofy.service.InvoiceLinesService;
import com.softmelon.sofy.service.InvoiceService;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private InvoiceLinesService invoiceLinesService;

	@PostMapping("/create")
	public ResponseEntity<?> createInvoice(@RequestBody CreateInvoiceRequest req) {
		invoiceService.save(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/edit/{id}")
	public ResponseEntity<?> editInvoice(@PathVariable("id") Long id, @RequestBody CreateInvoiceRequest req) {
		invoiceService.update(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(invoiceService.findAllCards());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable("id") Long id) {

		List<InvoiceLinesDTO> iLines = invoiceLinesService.findAllByInvoiceId(id);

		List<ProjectTimeLineDTO> timeLines = new ArrayList<>();

		iLines.forEach(line -> {
			if (line.getTimeLine() != null) {
				if (!line.getTimeLine().isEmpty()) {
					timeLines.addAll(line.getTimeLine());
				}
			}

		});

		List<InvoiceLineResponse> lines = iLines.stream().map(i -> new InvoiceLineResponse(i))
				.collect(Collectors.toList());

		return ResponseEntity.status(HttpStatus.OK).body(invoiceService.getInvoiceById(id, lines,
				timeLines.stream().map(tL -> new ReadProjectTimeLineResponse(tL)).collect(Collectors.toList())));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Long id) {
		invoiceService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/word/{id}")
	public ResponseEntity<?> downloadWord(@PathVariable("id") Long id) throws IOException, URISyntaxException {

		File file = invoiceService.generateInvoiceDoc(id);
		Path path = Paths.get(file.getAbsolutePath());
		ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

		return ResponseEntity.ok().headers(this.headers(file.getName())).contentLength(file.length())
				.contentType(MediaType.parseMediaType("application/octet-stream")).body(resource);
	}

	private HttpHeaders headers(String name) {

		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name);
		header.add("Cache-Control", "no-cache, no-store, must-revalidate");
		header.add("Pragma", "no-cache");
		header.add("Expires", "0");
		return header;

	}

}