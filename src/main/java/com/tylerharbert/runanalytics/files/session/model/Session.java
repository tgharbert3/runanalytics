package com.tylerharbert.runanalytics.files.session.model;

import com.tylerharbert.runanalytics.files.activity.model.Activities;

import jakarta.persistence.*;

import java.lang.Long;
import java.time.Instant;

@Entity(name = "sessions")
public class Session {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long sessionId;

	private Integer messageIndex;
	private Instant fitTimestamp;
	private Instant startedAt;
	private Double totalElapsedTime;
	private Double totalTimerTimeSeconds;
	private Double totalMovingTimeSeconds;
	private Double totalDistanceMeters;
	private Integer totalCalories;
	private Short averageHeartRate;
	private Short maximumHeartRate;
	private Short minimumHeartRate;
	private Short averageCadence;
	private Short maximumCadence;
	private Double averageSpeedMps;
	private Double maximumSpeedMps;
	private Integer totalAscentMeters;
	private Integer totalDescentMeters;
	private Integer numLaps;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "activity_id", nullable = false)
	private Activities activity;

	protected Session() {
	}

	public Session(
			Integer messageIndex,
			Instant fitTimestamp,
			Instant startedAt,
			Double totalElapsedTime,
			Double totalTimerTimeSeconds,
			Double totalMovingTimeSeconds,
			Double totalDistanceMeters,
			Integer totalCalories,
			Short averageHeartRate,
			Short maximumHeartRate,
			Short minimumHeartRate,
			Short averageCadence,
			Short maximumCadence,
			Double averageSpeedMps,
			Double maximumSpeedMps,
			Integer totalAscentMeters,
			Integer totalDescentMeters,
			Integer numLaps,
			Activities activity) {
		this.messageIndex = messageIndex;
		this.fitTimestamp = fitTimestamp;
		this.startedAt = startedAt;
		this.totalElapsedTime = totalElapsedTime;
		this.totalTimerTimeSeconds = totalTimerTimeSeconds;
		this.totalMovingTimeSeconds = totalMovingTimeSeconds;
		this.totalDistanceMeters = totalDistanceMeters;
		this.totalCalories = totalCalories;
		this.averageHeartRate = averageHeartRate;
		this.maximumHeartRate = maximumHeartRate;
		this.minimumHeartRate = minimumHeartRate;
		this.averageCadence = averageCadence;
		this.maximumCadence = maximumCadence;
		this.averageSpeedMps = averageSpeedMps;
		this.maximumSpeedMps = maximumSpeedMps;
		this.totalAscentMeters = totalAscentMeters;
		this.totalDescentMeters = totalDescentMeters;
		this.numLaps = numLaps;
		this.activity = activity;
	}

	public Long getSessionId() {
		return this.sessionId;
	}
}
