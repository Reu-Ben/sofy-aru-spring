package com.softmelon.sofy.invoice;

import org.springframework.beans.factory.annotation.Value;

import lombok.Data;

@Data
public class ServerDataConfiguration implements IData {

	@Value("${wordDocumentOutputPath}")
	private String outPutPath;

	@Value("${directoryToZip}")
	private String directoryToZip;

	@Value("${xmlDocumentPath}")
	private String xmlDocumentPath;

}
