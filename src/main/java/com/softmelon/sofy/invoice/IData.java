package com.softmelon.sofy.invoice;

import org.springframework.stereotype.Component;

@Component
public interface IData {

	public String getOutPutPath();

	public String getDirectoryToZip();

	public String getXmlDocumentPath();

	public String getQuotidianieta();

	public String getSostenibilita();
}
