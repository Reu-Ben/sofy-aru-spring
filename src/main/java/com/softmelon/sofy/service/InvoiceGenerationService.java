package com.softmelon.sofy.service;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.response.InvoiceDocResponse;
import com.softmelon.sofy.security.utils.FileZipper;

@Service
public class InvoiceGenerationService {

	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	private FileZipper fileZipper;

	private InputStream getInvoiceTemplate() throws IOException {
		return resourceLoader.getResource("classpath:invoice_template/document.xml").getInputStream();
	}

	private InputStream getPrivateInvoiceTemplate() throws IOException {
		return resourceLoader.getResource("classpath:private_invoice_template/document.xml").getInputStream();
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

	public File getInvoice(InvoiceDocResponse response) throws IOException {

		String origionalFile;
		if (response.getIsCompany()) {
			origionalFile = converDataOfInputStreamToString(getInvoiceTemplate());
		} else {
			origionalFile = converDataOfInputStreamToString(getPrivateInvoiceTemplate());
		}

		return copyStream(replaceFileContents(origionalFile, response));
	}

	private String replaceFileContents(String content, InvoiceDocResponse response) {
		return content.replaceAll("!!greeting!!", response.getGreeting())
				.replaceAll("!!invoice_referee!!", response.getInvoiceReferee())
				.replaceAll("!!address!!", response.getVia()).replaceAll("!!cap!!", response.getCap())
				.replaceAll("!!city!!", response.getCita())
				.replaceAll("!!document_date!!", parseDocDate(response.getDocDate()))
				.replaceAll("!!aru_referee!!", response.getAruReferee())
				.replaceAll("!!project_number!!", response.getProject_number())
				.replaceAll("!!team_members!!", response.getTeamMembers())
				.replaceAll("!!greetings!!", response.getGreetings())
				.replaceAll("!!payment_terms!!", response.getTerminePagamentoFattura())
				.replaceAll("!!invoice_number!!", response.getInvoiceNumber())
				.replaceAll("__azienda__", response.getSocieta());

	}

	private String parseDocDate(String date) {
		if (date != null) {
			String[] d = date.split("-");
			return d[2] + "-" + d[1] + "-" + d[0];
		} else {
			return null;
		}

	}

	private File copyStream(String data) throws IOException {

		final String lineSeperator = FileSystems.getDefault().getSeparator();

		String dir = System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files" + lineSeperator
				+ "elaboration" + lineSeperator + "word" + lineSeperator + "document.xml";
		String directoryToZip = System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files"
				+ lineSeperator + "elaboration";
		File file = new File(dir);

		FileWriter writerObj = new FileWriter(file, false);

		writerObj.write(data);
		writerObj.close();

		return createZip(directoryToZip, System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files"
				+ lineSeperator + "output" + lineSeperator + "file" + genRandomNumbver() + ".docx");
	}

	private int genRandomNumbver() {
		Random rand = new Random(1000);
		return rand.nextInt();
	}

	private File createZip(String from, String to) {
		fileZipper.zipDirectory(new File(from), to);
		return new File(to);
	}
}