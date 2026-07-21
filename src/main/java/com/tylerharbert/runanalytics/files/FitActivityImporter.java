package com.tylerharbert.runanalytics.files;

import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.util.HexFormat;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.lang.IllegalStateException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.garmin.fit.FitMessages;
import com.garmin.fit.ActivityMesg;
import com.tylerharbert.runanalytics.files.activity.model.Activities;
import com.tylerharbert.runanalytics.files.activity.model.ActivityFiles;
import com.tylerharbert.runanalytics.files.activity.service.ActivityFilesService;
import com.tylerharbert.runanalytics.files.activity.service.ActivitiesService;
import com.tylerharbert.runanalytics.files.errors.InvalidFileException;
import com.tylerharbert.runanalytics.files.fit.*;

@Service
public class FitActivityImporter {

	ActivityFilesService activityFilesService;
	ActivitiesService activitiesService;
	FitActivityDecoder fitActivityDecoder;

	public FitActivityImporter(
			ActivityFilesService activityFilesService,
			FitActivityDecoder fitActivityDecoder,
			ActivitiesService activitiesService) {
		this.activityFilesService = activityFilesService;
		this.fitActivityDecoder = fitActivityDecoder;
		this.activitiesService = activitiesService;
	}

	public void processFile(MultipartFile file) {

		InputStream fileStream;

		if (file.isEmpty()) {
			throw new InvalidFileException("Invalid filename");
		}

		String filename = file.getOriginalFilename();
		try {
			fileStream = file.getInputStream();
		} catch (IOException e) {
			throw new RuntimeException("Unable to get file Stream", e);
		}

		if (filename == null || filename.length() > 255) {
			throw new InvalidFileException("Invalid filename");
		}

		if (!filename.toLowerCase().endsWith(".fit")) {
			throw new InvalidFileException("Invalid Filename");
		}

		ActivityFiles activityFile = saveFileMetadata(file);
		FitMessages fitMessages = fitActivityDecoder.decode(fileStream);

		// Save the Activty. This could be really ineffienct of the db calls.
		// There is generally 1 Activity per file for running activities so this is ok
		// for now.
		// If needed chage the saving to use batches(saveall()) instead of loop through
		// each one.
		List<ActivityMesg> activityMesgs = fitMessages.getActivityMesgs();
		for (ActivityMesg activityMesg : activityMesgs) {
			Activities activities = new Activities(
					activityMesg.getTimestamp().getInstant(),
					activityMesg.getTotalTimerTime().doubleValue(),
					activityMesg.getType().toString(),
					activityMesg.getEvent().toString(),
					activityMesg.getEventType().toString(),
					activityFile);
			Activities activity = activitiesService.save(activities);
			System.out.printf("Saved activity for file %s", activity.getFileId().toString());
		}
	}

	private ActivityFiles saveFileMetadata(MultipartFile file) {
		String fileName = file.getOriginalFilename();
		String fileHash = calculateFileHash(file);
		Instant uploadedAt = Instant.now();
		ActivityFiles activityFiles = new ActivityFiles(fileName, fileHash, uploadedAt);

		return activityFilesService.save(activityFiles);
	}

	private String calculateFileHash(MultipartFile file) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");

			try (InputStream inputStream = file.getInputStream()) {
				byte[] buffer = new byte[8192];
				int bytesRead;

				while ((bytesRead = inputStream.read(buffer)) != -1) {
					digest.update(buffer, 0, bytesRead);
				}
			}

			byte[] hashBytes = digest.digest();
			return HexFormat.of().formatHex(hashBytes);
		} catch (IOException e) {
			throw new RuntimeException("Could not read uploaded file", e);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 is unavialable", e);
		}
	}
}
