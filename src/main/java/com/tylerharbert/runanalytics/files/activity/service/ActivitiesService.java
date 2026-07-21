package com.tylerharbert.runanalytics.files.activity.service;

import org.springframework.stereotype.Service;

import com.tylerharbert.runanalytics.files.activity.repository.ActivitiesRepository;
import com.tylerharbert.runanalytics.files.activity.model.Activities;

@Service
public class ActivitiesService {

	private final ActivitiesRepository activitiesRepository;

	public ActivitiesService(ActivitiesRepository activitiesRepository) {
		this.activitiesRepository = activitiesRepository;
	}

	public Activities save(Activities activities) {
		return this.activitiesRepository.save(activities);
	}
}
