package com.softmelon.sofy.invoice;

import org.springframework.beans.factory.annotation.Value;

import lombok.Data;

@Data
public class LocalHostConfiguration implements IData {

	@Value("${LocalHostwordDocumentOutputPath}")
	private String outPutPath;

	@Value("${LocalHostdirectoryToZip}")
	private String directoryToZip;

	@Value("${LocalHostxmlDocumentPath}")
	private String xmlDocumentPath;
}
