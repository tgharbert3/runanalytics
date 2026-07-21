package com.tylerharbert.runanalytics.files.fit;

import com.garmin.fit.FitDecoder;
import com.garmin.fit.FitMessages;
import com.garmin.fit.LapTrigger;
import com.garmin.fit.RecordMesg;
import com.garmin.fit.SessionMesg;
import com.garmin.fit.FitRuntimeException;

import com.tylerharbert.runanalytics.files.errors.FitDecodingException;

import java.io.InputStream;

import org.springframework.stereotype.Service;

@Service
public class FitActivityDecoder {

	public FitMessages decode(InputStream stream) {
		FitDecoder fitDecoder = new FitDecoder();
		FitMessages fitMessages;
		try {
			fitMessages = fitDecoder.decode(stream);
			printMessageSummary(fitMessages);
			return fitMessages;
		} catch (FitRuntimeException e) {
			throw new FitDecodingException("Unable to decode file", e);
		}
	}

	private void printMessageSummary(FitMessages fitMessages) {
		System.out.println(
				"File ID messages: " + fitMessages.getFileIdMesgs().size());

		System.out.println(
				"Session messages: " + fitMessages.getSessionMesgs().size());

		System.out.println(
				"Lap messages: " + fitMessages.getLapMesgs().size());

		System.out.println(
				"Record messages: " + fitMessages.getRecordMesgs().size());

		LapTrigger lap = fitMessages.getLapMesgs().getFirst().getLapTrigger();
		System.out.println("\nlap trigger: " + lap);

		if (!fitMessages.getSessionMesgs().isEmpty()) {
			SessionMesg session = fitMessages.getSessionMesgs().getFirst();

			System.out.println("\nSession summary:");
			System.out.println("Sport: " + session.getSport());
			System.out.println("Start time: " + session.getStartTime());
			System.out.println("Distance: " + session.getTotalDistance() + " meters");
			System.out.println("Timer time: " + session.getTotalTimerTime() + " seconds");
			System.out.println("Average heart rate: " + session.getAvgHeartRate());
			System.out.println("Maximum heart rate: " + session.getMaxHeartRate());
			System.out.println("Total ascent: " + session.getTotalAscent() + " meters");
		}

		if (!fitMessages.getRecordMesgs().isEmpty()) {
			RecordMesg record = fitMessages.getRecordMesgs().getFirst();

			System.out.println("Num records: " + fitMessages.getRecordMesgs().size());
			System.out.println("\nFirst record:");
			System.out.println("Timestamp: " + record.getTimestamp());
			System.out.println("Heart rate: " + record.getHeartRate());
			System.out.println("Cadence: " + record.getCadence());
			System.out.println("Distance: " + record.getDistance());
			System.out.println("Altitude: " + record.getAltitude());
		}
	}
}
