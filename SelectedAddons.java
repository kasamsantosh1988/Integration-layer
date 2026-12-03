package com.xerago.rsa.dto.privatecar.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "nilDepSelected", "windShieldSelected", "lossOfBaggageSelected", "keyReplacementSelected",
	"engineProtectorSelected", "vehicleReplacementSelected", "tyreCoverSelected", "ncbProtectorSelected","hybridElectricCarShieldSelected", "consumableCoverSelected", "payAsYouDriveMessage",
	"roadTaxSelected", "spareCarSelected", "roadSideAssistanceSelected","directableDiscountSelected","payAsYouDriveSelected", "evProtectionSelected", "emergencyMedicalExpensesCoverSelected", "nilDepMessage", "windShieldMessage",
	"lossOfBaggageMessage", "keyReplacementMessage", "engineProtectorMessage", "vehicleReplacementMessage", "hybridElectricCarShieldMessage", "consumableCoverMessage",
	"tyreCoverMessage", "ncbProtectorMessage", "roadTaxMessage", "spareCarMessage", "roadSideAssistanceMessage","directableDiscountMessage", "evProtectionMessage", "emergencyMedicalExpensesCoverMessage",
	"addonMessage", "addonInfo" })
public class SelectedAddons {

	@JsonProperty("nilDepSelected")
	private String nilDepSelected;

	@JsonProperty("windShieldSelected")
	private String windShieldSelected;

	@JsonProperty("roadSideAssistanceSelected")
	private String roadSideAssistanceSelected;

	@JsonProperty("lossOfBaggageSelected")
	private String lossOfBaggageSelected;

	@JsonProperty("keyReplacementSelected")
	private String keyReplacementSelected;

	@JsonProperty("engineProtectorSelected")
	private String engineProtectorSelected;

	@JsonProperty("vehicleReplacementSelected")
	private String vehicleReplacementSelected;

	@JsonProperty("TYRE_COVER_SELECTED")
	private String tyreCoverSelected;

	@JsonProperty("ncbProtectorSelected")
	private String ncbProtectorSelected;

	@JsonProperty("roadTaxSelected")
	private String roadTaxSelected;

	@JsonProperty("spareCarSelected")
	private String spareCarSelected;

	@JsonProperty("nilDepMessage")
	private String nilDepMessage;

	@JsonProperty("windShieldMessage")
	private String windShieldMessage;

	@JsonProperty("roadSideAssistanceMessage")
	private String roadSideAssistanceMessage;

	@JsonProperty("lossOfBaggageMessage")
	private String lossOfBaggageMessage;

	@JsonProperty("keyReplacementMessage")
	private String keyReplacementMessage;

	@JsonProperty("engineProtectorMessage")
	private String engineProtectorMessage;

	@JsonProperty("vehicleReplacementMessage")
	private String vehicleReplacementMessage;

	@JsonProperty("tyreCoverMessage")
	private String tyreCoverMessage;

	@JsonProperty("ncbProtectorMessage")
	private String ncbProtectorMessage;

	@JsonProperty("roadTaxMessage")
	private String roadTaxMessage;

	@JsonProperty("spareCarMessage")
	private String spareCarMessage;

	@JsonProperty("addonMessage")
	private String addonMessage;

	@JsonProperty("addonInfo")
	private String addonInfo;

	@JsonProperty("directableDiscountMessage")
	private String directableDiscountMessage;

	@JsonProperty("directableDiscountSelected")
	private String directableDiscountSelected;

	@JsonProperty("payAsYouDriveSelected")
	private String payAsYouDriveSelected;

	@JsonProperty("payAsYouDriveMessage")
	private String payAsYouDriveMessage;

	@JsonProperty("hybridElectricCarShieldSelected")
	private String hybridElectricCarShieldSelected;

	@JsonProperty("hybridElectricCarShieldMessage")
	private String hybridElectricCarShieldMessage;

	@JsonProperty("consumableCoverSelected")
	private String consumableCoverSelected;

	@JsonProperty("consumableCoverMessage")
	private String consumableCoverMessage;

	@JsonProperty("evProtectionSelected")
	private String evProtectionSelected;

	@JsonProperty("evProtectionMessage")
	private String evProtectionMessage;

	@JsonProperty("emergencyMedicalExpensesCoverSelected")
	private String emergencyMedicalExpensesCoverSelected;

	@JsonProperty("emergencyMedicalExpensesCoverMessage")
	private String emergencyMedicalExpensesCoverMessage;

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

	public String getLossOfBaggageSelected() {
		return lossOfBaggageSelected;
	}

	public void setLossOfBaggageSelected(String lossOfBaggageSelected) {
		this.lossOfBaggageSelected = lossOfBaggageSelected;
	}

	public String getKeyReplacementSelected() {
		return keyReplacementSelected;
	}

	public void setKeyReplacementSelected(String keyReplacementSelected) {
		this.keyReplacementSelected = keyReplacementSelected;
	}

	public String getEngineProtectorSelected() {
		return engineProtectorSelected;
	}

	public void setEngineProtectorSelected(String engineProtectorSelected) {
		this.engineProtectorSelected = engineProtectorSelected;
	}

	public String getVehicleReplacementSelected() {
		return vehicleReplacementSelected;
	}

	public void setVehicleReplacementSelected(String vehicleReplacementSelected) {
		this.vehicleReplacementSelected = vehicleReplacementSelected;
	}

	public String getTyreCoverSelected() {
		return tyreCoverSelected;
	}

	public void setTyreCoverSelected(String tyreCoverSelected) {
		this.tyreCoverSelected = tyreCoverSelected;
	}

	public String getNcbProtectorSelected() {
		return ncbProtectorSelected;
	}

	public void setNcbProtectorSelected(String ncbProtectorSelected) {
		this.ncbProtectorSelected = ncbProtectorSelected;
	}

	public String getRoadTaxSelected() {
		return roadTaxSelected;
	}

	public void setRoadTaxSelected(String roadTaxSelected) {
		this.roadTaxSelected = roadTaxSelected;
	}

	public String getSpareCarSelected() {
		return spareCarSelected;
	}

	public void setSpareCarSelected(String spareCarSelected) {
		this.spareCarSelected = spareCarSelected;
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

	public String getRoadSideAssistanceSelected() {
		return roadSideAssistanceSelected;
	}

	public void setRoadSideAssistanceSelected(String roadSideAssistanceSelected) {
		this.roadSideAssistanceSelected = roadSideAssistanceSelected;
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

	public String getRoadSideAssistanceMessage() {
		return roadSideAssistanceMessage;
	}

	public void setRoadSideAssistanceMessage(String roadSideAssistanceMessage) {
		this.roadSideAssistanceMessage = roadSideAssistanceMessage;
	}

	public String getLossOfBaggageMessage() {
		return lossOfBaggageMessage;
	}

	public void setLossOfBaggageMessage(String lossOfBaggageMessage) {
		this.lossOfBaggageMessage = lossOfBaggageMessage;
	}

	public String getKeyReplacementMessage() {
		return keyReplacementMessage;
	}

	public void setKeyReplacementMessage(String keyReplacementMessage) {
		this.keyReplacementMessage = keyReplacementMessage;
	}

	public String getEngineProtectorMessage() {
		return engineProtectorMessage;
	}

	public void setEngineProtectorMessage(String engineProtectorMessage) {
		this.engineProtectorMessage = engineProtectorMessage;
	}

	public String getVehicleReplacementMessage() {
		return vehicleReplacementMessage;
	}

	public void setVehicleReplacementMessage(String vehicleReplacementMessage) {
		this.vehicleReplacementMessage = vehicleReplacementMessage;
	}

	public String getTyreCoverMessage() {
		return tyreCoverMessage;
	}

	public void setTyreCoverMessage(String tyreCoverMessage) {
		this.tyreCoverMessage = tyreCoverMessage;
	}

	public String getNcbProtectorMessage() {
		return ncbProtectorMessage;
	}

	public void setNcbProtectorMessage(String ncbProtectorMessage) {
		this.ncbProtectorMessage = ncbProtectorMessage;
	}

	public String getRoadTaxMessage() {
		return roadTaxMessage;
	}

	public void setRoadTaxMessage(String roadTaxMessage) {
		this.roadTaxMessage = roadTaxMessage;
	}

	public String getSpareCarMessage() {
		return spareCarMessage;
	}

	public void setSpareCarMessage(String spareCarMessage) {
		this.spareCarMessage = spareCarMessage;
	}

	public String getDirectableDiscountMessage() {
		return directableDiscountMessage;
	}

	public void setDirectableDiscountMessage(String directableDiscountMessage) {
		this.directableDiscountMessage = directableDiscountMessage;
	}

	public String getDirectableDiscountSelected() {
		return directableDiscountSelected;
	}

	public void setDirectableDiscountSelected(String directableDiscountSelected) {
		this.directableDiscountSelected = directableDiscountSelected;
	}

	public String getPayAsYouDriveSelected() {
		return payAsYouDriveSelected;
	}

	public void setPayAsYouDriveSelected(String payAsYouDriveSelected) {
		this.payAsYouDriveSelected = payAsYouDriveSelected;
	}

	public String getPayAsYouDriveMessage() {
		return payAsYouDriveMessage;
	}

	public void setPayAsYouDriveMessage(String payAsYouDriveMessage) {
		this.payAsYouDriveMessage = payAsYouDriveMessage;
	}

	public String getHybridElectricCarShieldSelected() {
		return hybridElectricCarShieldSelected;
	}

	public void setHybridElectricCarShieldSelected(String hybridElectricCarShieldSelected) {
		this.hybridElectricCarShieldSelected = hybridElectricCarShieldSelected;
	}

	public String getHybridElectricCarShieldMessage() {
		return hybridElectricCarShieldMessage;
	}

	public void setHybridElectricCarShieldMessage(String hybridElectricCarShieldMessage) {
		this.hybridElectricCarShieldMessage = hybridElectricCarShieldMessage;
	}

	public String getConsumableCoverSelected() {
		return consumableCoverSelected;
	}

	public void setConsumableCoverSelected(String consumableCoverSelected) {
		this.consumableCoverSelected = consumableCoverSelected;
	}

	public String getConsumableCoverMessage() {
		return consumableCoverMessage;
	}

	public void setConsumableCoverMessage(String consumableCoverMessage) {
		this.consumableCoverMessage = consumableCoverMessage;
	}

	public String getEvProtectionSelected() {
		return evProtectionSelected;
	}

	public void setEvProtectionSelected(String evProtectionSelected) {
		this.evProtectionSelected = evProtectionSelected;
	}

	public String getEvProtectionMessage() {
		return evProtectionMessage;
	}

	public void setEvProtectionMessage(String evProtectionMessage) {
		this.evProtectionMessage = evProtectionMessage;
	}

	public String getEmergencyMedicalExpensesCoverSelected() {
		return emergencyMedicalExpensesCoverSelected;
	}

	public String getEmergencyMedicalExpensesCoverMessage() {
		return emergencyMedicalExpensesCoverMessage;
	}

	public void setEmergencyMedicalExpensesCoverSelected(String emergencyMedicalExpensesCoverSelected) {
		this.emergencyMedicalExpensesCoverSelected = emergencyMedicalExpensesCoverSelected;
	}

	public void setEmergencyMedicalExpensesCoverMessage(String emergencyMedicalExpensesCoverMessage) {
		this.emergencyMedicalExpensesCoverMessage = emergencyMedicalExpensesCoverMessage;
	}

}
