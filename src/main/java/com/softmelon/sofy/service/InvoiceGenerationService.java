package com.softmelon.sofy.service;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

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

	/*
	 * private Resource getElaborationDocument() throws IOException { return
	 * resourceLoader.getResource("classpath:invoice_elaboration/word/document.xml")
	 * ; }
	 */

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

	public void overRideOldTemplateFile() throws IOException {

		String origionalFile = converDataOfInputStreamToString(getInvoiceTemplate());

		copyStream(replaceFileContents(origionalFile));
	}

	private String replaceFileContents(String content) {
		return content.replaceAll("!!greeting!!", "Hello WOrld").replaceAll("!!invoice_referee!!", "Invoice Refereee")
				.replaceAll("!!company!!", "Company").replaceAll("!!address!!", "address").replaceAll("!!cap!!", "cap")
				.replaceAll("!!city!!", "city").replaceAll("!!document_date!!", "document_date");
	}

	private void copyStream(String data) throws IOException {

		final String lineSeperator = FileSystems.getDefault().getSeparator();

		String dir = System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files" + lineSeperator
				+ "elaboration" + lineSeperator + "word" + lineSeperator + "document.xml";
		String directoryToZip = System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files"
				+ lineSeperator + "elaboration";
		File file = new File(dir);

		FileWriter writerObj = new FileWriter(file, false);

		writerObj.write(data);
		writerObj.close();

		createZip(directoryToZip, System.getProperty("user.dir") + lineSeperator + "invoice_elaboration_files"
				+ lineSeperator + "output" + lineSeperator + "file.docx");
	}

	private void createZip(String from, String to) {
		fileZipper.zipDirectory(new File(from), to);
	}

}
