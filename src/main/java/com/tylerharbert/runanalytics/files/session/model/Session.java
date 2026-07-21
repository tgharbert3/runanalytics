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
	private Activities activityId;
}
