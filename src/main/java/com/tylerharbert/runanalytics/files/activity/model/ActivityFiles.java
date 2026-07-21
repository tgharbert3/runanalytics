package com.tylerharbert.runanalytics.files.activity.model;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.*;

import java.util.UUID;
import java.time.Instant;

@Entity
public class ActivityFiles {

	@Id
	@UuidGenerator
	private UUID fileId;

	@Column(nullable = false)
	private String orginalFilename;

	@Column(nullable = false)
	private String fileHash;

	private Instant uploadedAt;

	public ActivityFiles() {
	}

	public ActivityFiles(
			String orginalFilename,
			String fileHash,
			Instant uploadedAt) {
		this.orginalFilename = orginalFilename;
		this.fileHash = fileHash;
		this.uploadedAt = uploadedAt;
	}

	public UUID getFileId() {
		return this.fileId;
	}

	public String getOrginalFilename() {
		return this.orginalFilename;
	}

	public String getFileHash() {
		return this.fileHash;
	}

	public Instant getUploadedAt() {
		return this.uploadedAt;
	}

	public void setFileId(UUID newId) {
		this.fileId = newId;
	}

	public void setOrginalFilename(String newName) {
		this.orginalFilename = newName;
	}

}
