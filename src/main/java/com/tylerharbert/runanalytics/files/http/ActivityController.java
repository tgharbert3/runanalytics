package com.tylerharbert.runanalytics.files.http;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import com.tylerharbert.runanalytics.files.FitActivityImporter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ActivityController {

	private final FitActivityImporter fitActivityImporter;

	public ActivityController(FitActivityImporter fitActivityImporter) {
		this.fitActivityImporter = fitActivityImporter;
	}

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/upload")
	public String getUpload() {
		return "upload";
	}

	@PostMapping("/upload")
	public String handleFileUpload(@RequestParam("file") MultipartFile file) {

		fitActivityImporter.processFile(file);
		return "redirect:/";
	}

	@ExceptionHandler
	public String handle(Exception e) {
		return "error";
	}

}
