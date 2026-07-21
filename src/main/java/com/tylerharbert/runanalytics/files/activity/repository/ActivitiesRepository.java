package com.tylerharbert.runanalytics.files.activity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tylerharbert.runanalytics.files.activity.model.Activities;

import java.lang.Long;

public interface ActivitiesRepository extends JpaRepository<Activities, Long> {
}
