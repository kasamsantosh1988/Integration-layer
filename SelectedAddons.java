package com.xerago.rsa.dto.goodsandpassengercaryying.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "nilDepSelected", "windShieldSelected", "lossOfIncomeSelected", "emiProtectorSelected",
		"nilDepMessage", "windShieldMessage", "lossOfIncomeMessage", "emiProtectorMessage", "addonMessage",
		"addonInfo" })
public class SelectedAddons {

	@JsonProperty("nilDepSelected")
	private String nilDepSelected;

	@JsonProperty("windShieldSelected")
	private String windShieldSelected;

	@JsonProperty("lossOfIncomeSelected")
	private String lossOfIncomeSelected;

	@JsonProperty("emiProtectorSelected")
	private String emiProtectorSelected;

	@JsonProperty("nilDepMessage")
	private String nilDepMessage;

	@JsonProperty("windShieldMessage")
	private String windShieldMessage;

	@JsonProperty("lossOfIncomeMessage")
	private String lossOfIncomeMessage;

	@JsonProperty("emiProtectorMessage")
	private String emiProtectorMessage;

	@JsonProperty("addonMessage")
	private String addonMessage;

	@JsonProperty("addonInfo")
	private String addonInfo;

	public String getNilDepSelected() {
		return nilDepSelected;
	}

	public void setNilDepSelected(String nilDepSelected) {
		this.nilDepSelected = nilDepSelected;
	}

	public String getWindShieldSelected() {
		return windShieldSelected;
	}

	public void setWindShieldSelected(String windShieldSelected) {
		this.windShieldSelected = windShieldSelected;
	}

	public String getAddonMessage() {
		return addonMessage;
	}

	public void setAddonMessage(String addonMessage) {
		this.addonMessage = addonMessage;
	}

	public String getAddonInfo() {
		return addonInfo;
	}

	public void setAddonInfo(String addonInfo) {
		this.addonInfo = addonInfo;
	}

	public String getNilDepMessage() {
		return nilDepMessage;
	}

	public void setNilDepMessage(String nilDepMessage) {
		this.nilDepMessage = nilDepMessage;
	}

	public String getWindShieldMessage() {
		return windShieldMessage;
	}

	public void setWindShieldMessage(String windShieldMessage) {
		this.windShieldMessage = windShieldMessage;
	}

	public String getLossOfIncomeSelected() {
		return lossOfIncomeSelected;
	}

	public void setLossOfIncomeSelected(String lossOfIncomeSelected) {
		this.lossOfIncomeSelected = lossOfIncomeSelected;
	}

	public String getEmiProtectorSelected() {
		return emiProtectorSelected;
	}

	public void setEmiProtectorSelected(String emiProtectorSelected) {
		this.emiProtectorSelected = emiProtectorSelected;
	}

	public String getLossOfIncomeMessage() {
		return lossOfIncomeMessage;
	}

	public void setLossOfIncomeMessage(String lossOfIncomeMessage) {
		this.lossOfIncomeMessage = lossOfIncomeMessage;
	}

	public String getEmiProtectorMessage() {
		return emiProtectorMessage;
	}

	public void setEmiProtectorMessage(String emiProtectorMessage) {
		this.emiProtectorMessage = emiProtectorMessage;
	}


}
