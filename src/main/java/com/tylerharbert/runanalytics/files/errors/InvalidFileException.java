package com.tylerharbert.runanalytics.files.errors;

public class InvalidFileException extends RuntimeException {
	public InvalidFileException(String message) {
		super(message);
	}
}
