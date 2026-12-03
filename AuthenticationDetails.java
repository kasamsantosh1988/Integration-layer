package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class AuthenticationDetails {
	
	@ApiModelProperty(value = "API key to access the application", required = true, example = "310ZQmv/bYJMYrWQ1iYa7s43084=")
	private String apikey;
	
	@ApiModelProperty(value = "AgentId", required = true, example = "RSAI")
	private String agentId;
	
	@ApiModelProperty(value = "Partner", required = true, example = "RSAI")
	private String partner;

	public String getApikey() {
		return apikey;
	}

	public void setApikey(String apikey) {
		this.apikey = apikey;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getPartner() {
		return partner;
	}

	public void setPartner(String partner) {
		this.partner = partner;
	}
	


}
