package com.tylerharbert.runanalytics.files;

import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.lang.IllegalStateException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.garmin.fit.FitMessages;
import com.garmin.fit.SessionMesg;
import com.garmin.fit.ActivityMesg;
import com.garmin.fit.DateTime;

import com.tylerharbert.runanalytics.files.activity.model.Activities;
import com.tylerharbert.runanalytics.files.activity.model.ActivityFiles;
import com.tylerharbert.runanalytics.files.activity.service.ActivityFilesService;
import com.tylerharbert.runanalytics.files.activity.service.ActivitiesService;
import com.tylerharbert.runanalytics.files.errors.InvalidFileException;
import com.tylerharbert.runanalytics.files.fit.FitActivityDecoder;
import com.tylerharbert.runanalytics.files.session.service.SessionService;
import com.tylerharbert.runanalytics.files.session.model.Session;

@Service
public class FitActivityImporter {

	private static final int BATCH_SIZE = 500;

	ActivityFilesService activityFilesService;
	ActivitiesService activitiesService;
	SessionService sessionService;
	FitActivityDecoder fitActivityDecoder;

	public FitActivityImporter(
			ActivityFilesService activityFilesService,
			FitActivityDecoder fitActivityDecoder,
			ActivitiesService activitiesService,
			SessionService sessionService) {
		this.activityFilesService = activityFilesService;
		this.fitActivityDecoder = fitActivityDecoder;
		this.activitiesService = activitiesService;
		this.sessionService = sessionService;
	}

	public void processFile(MultipartFile file) {

		InputStream fileStream;
		String filename = file.getOriginalFilename();

		if (file.isEmpty()) {
			throw new InvalidFileException("Invalid filename");
		}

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

		if (activityMesgs.isEmpty() || activityMesgs.size() > 1) {
			throw new IllegalArgumentException("Fit activity file does not contain one Activity Mesg");
		}
		ActivityMesg activity = activityMesgs.getFirst();
		Activities activities = new Activities(
				toInstant(activity.getTimestamp()),
				toDouble(activity.getTotalTimerTime()),
				activity.getType().toString(),
				activity.getEvent().toString(),
				activity.getEventType().toString(),
				activityFile);

		Activities savedActivity = activitiesService.save(activities);
		System.out.printf("Added Activity Id: %d\n", savedActivity.getActivityId());

		List<Session> sessionList = new ArrayList<Session>(BATCH_SIZE);

		List<SessionMesg> sessionMesgs = fitMessages.getSessionMesgs();
		for (SessionMesg sessionMesg : sessionMesgs) {
			Session session = new Session(
					sessionMesg.getMessageIndex(),
					toInstant(sessionMesg.getTimestamp()),
					toInstant(sessionMesg.getStartTime()),
					toDouble(sessionMesg.getTotalElapsedTime()),
					toDouble(sessionMesg.getTotalTimerTime()),
					toDouble(sessionMesg.getTotalMovingTime()),
					toDouble(sessionMesg.getTotalDistance()),
					sessionMesg.getTotalCalories(),
					sessionMesg.getAvgHeartRate(),
					sessionMesg.getMaxHeartRate(),
					sessionMesg.getMinHeartRate(),
					sessionMesg.getAvgCadence(),
					sessionMesg.getMaxCadence(),
					toDouble(sessionMesg.getAvgSpeed()),
					toDouble(sessionMesg.getMaxSpeed()),
					sessionMesg.getTotalAscent(),
					sessionMesg.getTotalDescent(),
					sessionMesg.getNumLaps(),
					savedActivity);

			sessionList.add(session);
		}

		// TODO: Handle the case where there are more than 500 sessions
		List<Session> savedSessions = sessionService.saveAll(sessionList);
		System.out.printf("Num saved sessions: %d\n", savedSessions.size());
	}

	private ActivityFiles saveFileMetadata(MultipartFile file) {
		String fileName = file.getOriginalFilename();
		String fileHash = calculateFileHash(file);
		Instant uploadedAt = Instant.now();
		ActivityFiles activityFiles = new ActivityFiles(fileName, fileHash, uploadedAt);

		return activityFilesService.save(activityFiles);
	}

	private Double toDouble(Number value) {
		return value == null ? null : value.doubleValue();
	}

	private Instant toInstant(DateTime value) {
		return value == null ? null : value.getInstant();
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
