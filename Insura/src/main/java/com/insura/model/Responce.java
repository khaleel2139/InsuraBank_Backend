package com.insura.model;

import org.springframework.stereotype.Component;

@Component
public class Responce {

	int statusCode;
	boolean isError;
	Object Result;

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public boolean isError() {
		return isError;
	}

	public void setError(boolean isError) {
		this.isError = isError;
	}

	public Object getResult() {
		return Result;
	}

	public void setResult(Object result) {
		Result = result;
	}

	@Override
	public String toString() {
		return "Responce [statusCode=" + statusCode + ", isError=" + isError + ", Result=" + Result + "]";
	}

}
