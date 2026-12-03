/**
 * 
 */
package com.xerago.rsa.dto.privatecar.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRootName;

/**
 * @author pandiaraj
 *
 */
@JsonRootName(value = "PREMIUMDETAILS")
@JsonPropertyOrder({ "data", "status" })
public class PremiumDetails {

	@JsonProperty("Status")
	private Status status;

	@JsonProperty("DATA")
	private PremiumDetailsData data;
	
	@JsonProperty("Message")
	private String message;
	
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public PremiumDetailsData getData() {
		return data;
	}
	public void setData(PremiumDetailsData data) {
		this.data = data;
	}

}
