package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.model.Invoice;

@Mapper(componentModel = "spring")
public interface InvoiceMapper extends IMapper<Invoice, InvoiceDTO> {

}
