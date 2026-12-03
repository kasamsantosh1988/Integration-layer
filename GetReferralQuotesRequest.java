package com.xerago.rsa.dto.privatecar.request;

import com.fasterxml.jackson.annotation.JsonRootName;

import io.swagger.annotations.ApiModelProperty;



@JsonRootName("GREFERRALQUOTESREQUEST")
public class GetReferralQuotesRequest {
	
	@ApiModelProperty(value = "Product")
	private String product;
	@ApiModelProperty(value = "Agent Id")
	private String agentId;
	@ApiModelProperty(value = "Quote Id")
	private String quoteId;
	@ApiModelProperty(value = "Status")
	private char status;
	@ApiModelProperty(value = "Validity")
	private String validity;
	@ApiModelProperty(value = "Quote Date")
	private String quoteDate;

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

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

	public char getStatus() {
		return status;
	}

	public void setStatus(char status) {
		this.status = status;
	}

	public String getValidity() {
		return validity;
	}

	public void setValidity(String validity) {
		this.validity = validity;
	}

	public String getQuoteDate() {
		return quoteDate;
	}

	public void setQuoteDate(String quoteDate) {
		this.quoteDate = quoteDate;
	}

	
	
	
	

}
