package com.xerago.rsa.dto.privatecar.response;

import io.swagger.annotations.ApiModelProperty;

public class UpdateReferralQuotesRes {
	
	@ApiModelProperty(value = "agent_id")
	private String agentId;
	
	@ApiModelProperty(value = "quote_id")
	private String quoteId;
	
	@ApiModelProperty(value = "referralStatus")
	private String referralStatus;
	
	@ApiModelProperty(value = "status")
	private char status;

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(String quoteId) {
		this.quoteId = quoteId;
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
