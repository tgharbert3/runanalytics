package com.tylerharbert.runanalytics.files.http;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import com.tylerharbert.runanalytics.files.FitActivityImporter;

@Controller
public class ActivityController {

	private final FitActivityImporter fitActivityImporter;

	public ActivityController(FitActivityImporter fitActivityImporter) {
		this.fitActivityImporter = fitActivityImporter;
	}

	@GetMapping("/test")
	public String testController() {
		System.out.print("Testing");
		return "test";
	}

	@PostMapping("/upload")
	public String handleFileUpload(@RequestParam("file") MultipartFile file) {

		fitActivityImporter.processFile(file);
		return "redirect:/test";
	}

	@ExceptionHandler
	public String handle(Exception e) {
		return "error";
	}

}
