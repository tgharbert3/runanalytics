package com.tylerharbert.runanalytics.files.activity.repository;

import com.tylerharbert.runanalytics.files.activity.model.ActivityFiles;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityFileRepository extends JpaRepository<ActivityFiles, UUID> {

	boolean existsByFileHash(String fileHash);
}
