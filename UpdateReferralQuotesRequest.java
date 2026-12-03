package com.xerago.rsa.dto.privatecar.request;

import io.swagger.annotations.ApiModelProperty;

public class UpdateReferralQuotesRequest {
	
	@ApiModelProperty(value = "quote_id")
	private String quoteId;
	
	@ApiModelProperty(value = "agent_id")
	private String agentId;
	
	@ApiModelProperty(value = "referralStatus")
	private String referralStatus;
	
	@ApiModelProperty(value = "status")
	private char status;

	public String getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(String quoteId) {
		this.quoteId = quoteId;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getReferralStatus() {
		return referralStatus;
	}

	public void setReferralStatus(String referralStatus) {
		this.referralStatus = referralStatus;
	}

	public char getStatus() {
		return status;
	}

	public void setStatus(char status) {
		this.status = status;
	}
	
	
	
	

}
