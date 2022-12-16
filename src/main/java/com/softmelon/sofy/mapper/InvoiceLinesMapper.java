package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.model.InvoiceLines;

@Mapper(componentModel = "spring")
public interface InvoiceLinesMapper extends IMapper<InvoiceLines, InvoiceLinesDTO> {

}
