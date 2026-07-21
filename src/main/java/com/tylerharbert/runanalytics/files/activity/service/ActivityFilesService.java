package com.tylerharbert.runanalytics.files.activity.service;

import org.springframework.stereotype.Service;

import com.tylerharbert.runanalytics.files.activity.repository.ActivityFileRepository;
import com.tylerharbert.runanalytics.files.activity.model.ActivityFiles;

@Service
public class ActivityFilesService {

	private final ActivityFileRepository activityFileRepository;

	public ActivityFilesService(ActivityFileRepository repository) {
		this.activityFileRepository = repository;
	}

	public ActivityFiles save(ActivityFiles activityFile) {

		// if (activityFileRepository.existsByFileHash(activityFile.getFileHash())) {
		// System.err.println("File already exists");
		// throw new RuntimeException("File already exists");
		// }
		return activityFileRepository.save(activityFile);
	}
}
