package com.tylerharbert.runanalytics.files.activity.model;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "activities")
public class Activities {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long activityId;

	private Instant fitTimestamp;

	private double totalTimerSeconds;
	private String activityType;
	private String event;
	private String eventType;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "file_id", nullable = false)
	private ActivityFiles fileId;

	public Activities() {
	};

	public Activities(
			Instant fitTimestamp,
			double totalTimerSeconds,
			String activityType,
			String event,
			String eventType,
			ActivityFiles fileId) {
		this.fitTimestamp = fitTimestamp;
		this.totalTimerSeconds = totalTimerSeconds;
		this.activityType = activityType;
		this.event = event;
		this.eventType = eventType;
		this.fileId = fileId;
	};

	public long getActivityId() {
		return this.activityId;
	}

	public Instant getFitTimestamp() {
		return this.fitTimestamp;
	}

	public double getTotalTimerSeconds() {
		return this.totalTimerSeconds;
	}

	public String getActivityType() {
		return this.activityType;
	}

	public String getEvent() {
		return this.event;
	}

	public String getEventType() {
		return this.eventType;
	}

	public ActivityFiles getFileId() {
		return this.fileId;
	}

	public void setActivityId(long newId) {
		this.activityId = newId;
	}

	public void setFitTimestamp(Instant newTimestamp) {
		this.fitTimestamp = newTimestamp;
	}

	public void setTotalTimerSeconds(double newTimer) {
		this.totalTimerSeconds = newTimer;
	}

	public void setActivityType(String newType) {
		this.activityType = newType;
	}

	public void setEvent(String newEvent) {
		this.event = newEvent;
	}

	public void setEventType(String newType) {
		this.eventType = newType;
	}
}
