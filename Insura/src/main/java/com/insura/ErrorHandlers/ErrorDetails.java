package com.insura.ErrorHandlers;

import java.util.Date;

import org.springframework.http.HttpStatus;

public class ErrorDetails {

	private Date timestamp;
	private String message;
	private String description;
	private Integer StatusCode;
	
	public ErrorDetails(Date timestamp, String message, String description, Integer StatusCode) {
		// TODO Auto-generated constructor stub
		super();
		this.timestamp = timestamp;
		this.message = message;
		this.description = description;
		this.StatusCode = StatusCode;
	}

	public Integer getStatusCode() {
		return StatusCode;
	}

	public void setStatusCode(Integer statusCode) {
		StatusCode = statusCode;
	}

	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "ErrorDetails [timestamp=" + timestamp + ", message=" + message + ", description=" + description
				+ ", StatusCode=" + StatusCode + "]";
	}
	
	
}
