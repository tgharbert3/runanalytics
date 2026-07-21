package com.tylerharbert.runanalytics.activity.http.dto;

import java.time.Instant;

public class ActivityFileDto {

	private String orginialFilename;
	private String fileHash;
	private Instant uploadedAt;

	public ActivityFileDto() {
	}

	public ActivityFileDto(String originalFilename) {
		this.orginialFilename = originalFilename;
		this.fileHash = null;
		this.uploadedAt = null;
	}

	public String getoriginalFilename() {
		return this.orginialFilename;
	}

	public String getFileHash() {
		return this.fileHash;
	}

	public Instant getUploadedAt() {
		return this.uploadedAt;
	}

	public void setOriginalFilename(String newName) {
		this.orginialFilename = newName;
	}

	public void setFileHash(String fileHash) {
		this.fileHash = fileHash;
	}

	public void setUploadedAt(Instant uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

}
