package com.xerago.rsa.dto.goodsandpassengercaryying.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Status {
	
	@JsonProperty("StatusCode")
	private String statusCode;
	
	@JsonProperty("Message")
	private String message;
	 
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	 
	 

}
