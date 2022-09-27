package com.softmelon.sofy.service;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.softmelon.sofy.exceptions.FileUploadFailedException;

@Service
public class FileService {

	private final String UPLOADED_FOLDER = System.getProperty("user.dir") + "\\project_files\\";

	public List<String> uploadProjectFiles(List<MultipartFile> files, Long id) throws FileUploadFailedException {

		List<String> paths = new ArrayList<>();
		for (MultipartFile file : files) {
			if (file.isEmpty()) {
				throw new FileUploadFailedException("THE CURRENT FILE IS EMPTY");
			}
		}
		for (MultipartFile file : files) {
			try {
				byte[] bytes = file.getBytes();
				Path path = Paths.get(UPLOADED_FOLDER + file.getOriginalFilename());
				Files.write(path, bytes);
				paths.add(path.toString());
			} catch (IOException e) {
				throw new FileUploadFailedException(e.getMessage());
			}
		}
		return paths;
	}

	public Boolean deleteFile(String path) {
		File file = new File(path);
		if (file.delete()) {
			return true;
		} else {
			return false;
		}
	}

	public List<Resource> loadProjectFiles(String path) {
		try {
			Resource r = new UrlResource(path);
		} catch (MalformedURLException exception) {

		}
		return null;
	}

}
