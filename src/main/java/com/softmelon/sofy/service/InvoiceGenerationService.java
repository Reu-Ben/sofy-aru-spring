package com.softmelon.sofy.service;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.file.FileSystems;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.invoice.IData;
import com.softmelon.sofy.response.InvoiceDocResponse;
import com.softmelon.sofy.security.utils.FileZipper;

@Service
public class InvoiceGenerationService {

	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	private FileZipper fileZipper;

	@Autowired
	private IData iData;

	public File getInvoice(InvoiceDocResponse response) throws IOException, URISyntaxException {

		String origionalFile;
		if (response.getIsCompany()) {
			origionalFile = converDataOfInputStreamToString(getCompanyInvoiceTemplate());
		} else {
			origionalFile = converDataOfInputStreamToString(getPrivateInvoiceTemplate());
		}

		return copyStream(replaceFileContents(origionalFile, response));
	}

	private InputStream getCompanyInvoiceTemplate() throws IOException {
		return resourceLoader.getResource("classpath:invoice_template/document.xml").getInputStream();
	}

	private InputStream getPrivateInvoiceTemplate() throws IOException {
		return resourceLoader.getResource("classpath:private_invoice_template/document.xml").getInputStream();
	}

	private File copyStream(String data) throws IOException, URISyntaxException {

		final String lineSeperator = FileSystems.getDefault().getSeparator();

		FileWriter writerObj = new FileWriter(new File(iData.getXmlDocumentPath().trim()), false);
		writerObj.write(data);
		writerObj.close();
		return createZip(iData.getDirectoryToZip().trim(),
				iData.getOutPutPath().trim() + lineSeperator + "file" + genRandomNumbver() + ".docx");
	}

	private String converDataOfInputStreamToString(InputStream stream) throws IOException {
		String outPut = "";

		DataInputStream dataInputStr = new DataInputStream(stream);

		int count = stream.available();
		// Create byte array
		byte[] b = new byte[count];
		// Read data into byte array
		int bytes = dataInputStr.read(b);
		for (byte by : b) {
			// Print the character
			outPut += (char) by;
		}
		return outPut;
	}

	private String replaceFileContents(String content, InvoiceDocResponse response) {
		String accentedA = "\u00E0";
		String obj = "";
		String paymentTerms = "";
		if (response.getObject() != null) {
			if (response.getObject().equals("view_content")) {
				return content;
			}
			obj = response.getObject();
		}
		if (response.getTerminePagamentoFattura() != null) {
			paymentTerms = response.getTerminePagamentoFattura();
		}

		return content.replaceAll("!!greeting!!", response.getGreeting())
				.replaceAll("!!invoice_referee!!", response.getInvoiceReferee())
				.replaceAll("!!address!!", response.getVia()).replaceAll("!!cap!!", response.getCap())
				.replaceAll("!!city!!", response.getCita())
				.replaceAll("!!document_date!!", swissDate(parseDocDate(response.getDocDate())))
				.replaceAll("!!aru_referee!!", response.getAruRefAndPM())
				.replaceAll("!!project_number!!", response.getProject_number())
				.replaceAll("!!team_members!!", response.getTeamMembers())
				.replaceAll("!!greetings!!", response.getGreetings()).replaceAll("!!payment_terms!!", paymentTerms)
				.replaceAll("!!invoice_number!!", response.getInvoiceNumber())
				.replaceAll("__azienda__", response.getSocieta()).replaceAll("!!OBJECT!!", obj)
				.replace("!!!sostenibilita!!!", iData.getSostenibilita()) // add accented A
				.replace("!!quotidianita!!", iData.getQuotidianieta()); // add accented A

	}

	private String parseDocDate(String date) {
		if (date != null) {
			String[] d = date.split("-");
			return d[2] + "-" + d[1] + "-" + d[0];
		} else {
			return null;
		}

	}

	private String swissDate(String date) {
		if (date == null)
			return null;
		return date.replace("-", ".");
	}

	private int genRandomNumbver() {
		Random rand = new Random(1000);
		return rand.nextInt();
	}

	private File createZip(String dir, String to) {
		System.out.println("WE GOT HERE");
		fileZipper.zipDirectory(new File(dir), to);
		return new File(to);
	}
}