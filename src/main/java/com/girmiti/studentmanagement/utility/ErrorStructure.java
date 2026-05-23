package com.girmiti.studentmanagement.utility;

import org.springframework.stereotype.Component;

@Component
public class ErrorStructure {
	private int errorCode;
	private String errorMessage;
	public int getErrorCode() {
		return errorCode;
	}
	public ErrorStructure setErrorCode(int errorCode) {
		this.errorCode = errorCode;
		return this;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public ErrorStructure setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
		return this;
	}

}
