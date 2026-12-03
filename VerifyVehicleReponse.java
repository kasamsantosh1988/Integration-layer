package com.xerago.rsa.dto.privatecar.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VerifyVehicleReponse {
	@JsonProperty("Message")
	private String successMsg;
	@JsonProperty("Error")
	private String errorMsg;

	public String getSuccessMsg() {
		return successMsg;
	}

	public void setSuccessMsg(String successMsg) {
		this.successMsg = successMsg;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

}
