package com.softmelon.sofy.service.wrappers;

import java.util.List;

import com.softmelon.sofy.model.Invoice;
import com.softmelon.sofy.model.InvoiceLines;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InvoiceDetails {

	private Invoice invoice;

	private List<InvoiceLines> lines;
}
