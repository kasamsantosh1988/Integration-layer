package com.xerago.rsa.dto.privatecar.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "basicPremiumAndNonElectricalAccessories", "basicPremium", "nonElectricalAccessories", "electricalAccessories", "biFuelKit", "fiberGlassTank",
		"automobileAssociationDiscount", "voluntaryDeductables", "voluntaryDeductable", "noClaimBonus","payAsYouDrive",
		"depreciationWaiver", "engineProtector", "ncbProtector", "windShieldGlass", "lifeTimeRoadTax", "spareCar",
		"invoicePriceInsurance", "lossOfBaggage", "totalOdPremium", "keyReplacement", "towingChargesCoverPremium", 
		"vehicleReplacementCover","roadSideAssistanceCover", "directableCover","geoExtension", "hybridElectricCarShield", "evProtectionCoverPremium", "antiTheftDiscount", "emergencyMedicalExpensesCover"})
public class OdPremium {
	
	@JsonProperty("BASIC_PREMIUM_AND_NON_ELECTRICAL_ACCESSORIES")
	private String basicPremiumAndNonElectricalAccessories;
	
	@JsonProperty("BASIC_PREMIUM")
	private String basicPremium;
	
	@JsonProperty("NON_ELECTRICAL_ACCESSORIES")
	private String nonElectricalAccessories;
	
	@JsonProperty("ELECTRICAL_ACCESSORIES")
	private String electricalAccessories;
	
	@JsonProperty("BI_FUEL_KIT")
	private String biFuelKit;
	
	@JsonProperty("FIBER_GLASS_TANK")
	private String fiberGlassTank;
	
	@JsonProperty("AUTOMOBILE_ASSOCIATION_DISCOUNT")
	private String automobileAssociationDiscount;
	
	@JsonProperty("VOLUNTARY_DEDUCTABLES")
	private String voluntaryDeductables;
	
	@JsonProperty("VOLUNTARY_DEDUCTABLE")
	private String voluntaryDeductable;
	
	@JsonProperty("NO_CLAIM_BONUS")
	private String noClaimBonus;
	
	@JsonProperty("DEPRECIATION_WAIVER")
	private String depreciationWaiver;
	
	@JsonProperty("ENGINE_PROTECTOR")
	private String engineProtector;
	
	@JsonProperty("NCB_PROTECTOR")
	private String ncbProtector;
	
	@JsonProperty("WIND_SHIELD_GLASS")
	private String windShieldGlass;
	
	@JsonProperty("LIFE_TIME_ROAD_TAX")
	private String lifeTimeRoadTax;
	
	@JsonProperty("PAY_AS_YOU_DRIVE")
	private String payAsYouDrive;
	
	@JsonProperty("SPARE_CAR")
	private String spareCar;
	
	@JsonProperty("INVOICE_PRICE_INSURANCE")
	private String invoicePriceInsurance;
	
	@JsonProperty("LOSS_OF_BAGGAGE")
	private String lossOfBaggage;
	
	@JsonProperty("TOTAL_OD_PREMIUM")
	private String totalOdPremium;
	
	@JsonProperty("KEY_REPLACEMENT")
	private String keyReplacement;
	
	@JsonProperty("TOWING_CHARGES_COVER_PREMIUM")
	private String towingChargesCoverPremium;
	
	@JsonProperty("TYRE_COVER")
	private String tyreCover;
	
	@JsonProperty("VEHICLE_REPLACEMENT_COVER")
	private String vehicleReplacementCover;
	
	//DCM-619
	@JsonProperty("ROADSIDE_ASSISTANCE_COVER")
	private String roadSideAssistanceCover;

	@JsonProperty("DIRECTABLE_DISCOUNT_PREMIUM")
	private String directableCover;
	
	@JsonProperty("HYBRID_ELECTRIC_CAR_SHIELD")
	private String hybridElectricCarShield;

	@JsonProperty("CONSUMABLE_COVER")
	private String consumableCover;

	@JsonProperty("OD_GEO_EXTENSION")
	private String geoExtension;
	
	@JsonProperty("ANTI_THEFT_DISCOUNT")
	private String antiTheftDiscount;

	@JsonProperty("PHYSICALLY_CHALLENGED_DISCOUNT")
	private String physicallyChallenged;

	@JsonProperty("EV_PROTECTION_PREMIUM")
	private String evProtectionCoverPremium;

	@JsonProperty("EMERGENCY_MEDICAL_EXPENSES_COVER")
	private String emergencyMedicalExpensesCover;

	public String getBasicPremiumAndNonElectricalAccessories() {
		return basicPremiumAndNonElectricalAccessories;
	}
	public void setBasicPremiumAndNonElectricalAccessories(String basicPremiumAndNonElectricalAccessories) {
		this.basicPremiumAndNonElectricalAccessories = basicPremiumAndNonElectricalAccessories;
	}
	public String getElectricalAccessories() {
		return electricalAccessories;
	}
	public void setElectricalAccessories(String electricalAccessories) {
		this.electricalAccessories = electricalAccessories;
	}
	public String getBiFuelKit() {
		return biFuelKit;
	}
	public void setBiFuelKit(String biFuelKit) {
		this.biFuelKit = biFuelKit;
	}
	public String getFiberGlassTank() {
		return fiberGlassTank;
	}
	public void setFiberGlassTank(String fiberGlassTank) {
		this.fiberGlassTank = fiberGlassTank;
	}
	public String getAutomobileAssociationDiscount() {
		return automobileAssociationDiscount;
	}
	public void setAutomobileAssociationDiscount(String automobileAssociationDiscount) {
		this.automobileAssociationDiscount = automobileAssociationDiscount;
	}
	public String getVoluntaryDeductables() {
		return voluntaryDeductables;
	}
	public void setVoluntaryDeductables(String voluntaryDeductables) {
		this.voluntaryDeductables = voluntaryDeductables;
	}
	public String getVoluntaryDeductable() {
		return voluntaryDeductable;
	}
	public void setVoluntaryDeductable(String voluntaryDeductable) {
		this.voluntaryDeductable = voluntaryDeductable;
	}
	public String getNoClaimBonus() {
		return noClaimBonus;
	}
	public void setNoClaimBonus(String noClaimBonus) {
		this.noClaimBonus = noClaimBonus;
	}
	public String getDepreciationWaiver() {
		return depreciationWaiver;
	}
	public void setDepreciationWaiver(String depreciationWaiver) {
		this.depreciationWaiver = depreciationWaiver;
	}
	public String getEngineProtector() {
		return engineProtector;
	}
	public void setEngineProtector(String engineProtector) {
		this.engineProtector = engineProtector;
	}
	public String getNcbProtector() {
		return ncbProtector;
	}
	public void setNcbProtector(String ncbProtector) {
		this.ncbProtector = ncbProtector;
	}
	public String getWindShieldGlass() {
		return windShieldGlass;
	}
	public void setWindShieldGlass(String windShieldGlass) {
		this.windShieldGlass = windShieldGlass;
	}
	public String getLifeTimeRoadTax() {
		return lifeTimeRoadTax;
	}
	public void setLifeTimeRoadTax(String lifeTimeRoadTax) {
		this.lifeTimeRoadTax = lifeTimeRoadTax;
	}
	public String getSpareCar() {
		return spareCar;
	}
	public void setSpareCar(String spareCar) {
		this.spareCar = spareCar;
	}
	public String getInvoicePriceInsurance() {
		return invoicePriceInsurance;
	}
	public void setInvoicePriceInsurance(String invoicePriceInsurance) {
		this.invoicePriceInsurance = invoicePriceInsurance;
	}
	public String getLossOfBaggage() {
		return lossOfBaggage;
	}
	public void setLossOfBaggage(String lossOfBaggage) {
		this.lossOfBaggage = lossOfBaggage;
	}
	public String getTotalOdPremium() {
		return totalOdPremium;
	}
	public void setTotalOdPremium(String totalOdPremium) {
		this.totalOdPremium = totalOdPremium;
	}
	public String getKeyReplacement() {
		return keyReplacement;
	}
	public void setKeyReplacement(String keyReplacement) {
		this.keyReplacement = keyReplacement;
	}
	public String getTowingChargesCoverPremium() {
		return towingChargesCoverPremium;
	}
	public void setTowingChargesCoverPremium(String towingChargesCoverPremium) {
		this.towingChargesCoverPremium = towingChargesCoverPremium;
	}
	public String getTyreCover() {
		return tyreCover;
	}
	public void setTyreCover(String tyreCover) {
		this.tyreCover = tyreCover;
	}
	public String getVehicleReplacementCover() {
		return vehicleReplacementCover;
	}
	public void setVehicleReplacementCover(String vehicleReplacementCover) {
		this.vehicleReplacementCover = vehicleReplacementCover;
	}
	public String getRoadSideAssistanceCover() {
		return roadSideAssistanceCover;
	}
	public void setRoadSideAssistanceCover(String roadSideAssistanceCover) {
		this.roadSideAssistanceCover = roadSideAssistanceCover;
	}
	public String getDirectableCover() {
		return directableCover;
	}
	public void setDirectableCover(String directableCover) {
		this.directableCover = directableCover;
	}
	public String getGeoExtension() {
		return geoExtension;
	}
	public void setGeoExtension(String geoExtension) {
		this.geoExtension = geoExtension;
	}
	public String getBasicPremium() {
		return basicPremium;
	}
	public void setBasicPremium(String basicPremium) {
		this.basicPremium = basicPremium;
	}
	public String getNonElectricalAccessories() {
		return nonElectricalAccessories;
	}
	public void setNonElectricalAccessories(String nonElectricalAccessories) {
		this.nonElectricalAccessories = nonElectricalAccessories;
	}
	public String getPayAsYouDrive() {
		return payAsYouDrive;
	}
	public void setPayAsYouDrive(String payAsYouDrive) {
		this.payAsYouDrive = payAsYouDrive;
	}
	public String getHybridElectricCarShield() {
		return hybridElectricCarShield;
	}
	public void setHybridElectricCarShield(String hybridElectricCarShield) {
		this.hybridElectricCarShield = hybridElectricCarShield;
	}
	public String getAntiTheftDiscount() {
		return antiTheftDiscount;
	}
	public void setAntiTheftDiscount(String antiTheftDiscount) {
		this.antiTheftDiscount = antiTheftDiscount;
	}
	public String getConsumableCover() {
		return consumableCover;
	}
	public void setConsumableCover(String consumableCover) {
		this.consumableCover = consumableCover;
	}
	public String getPhysicallyChallenged() {
		return physicallyChallenged;
	}
	public void setPhysicallyChallenged(String physicallyChallenged) {
		this.physicallyChallenged = physicallyChallenged;
	}
	public String getEvProtectionCoverPremium() {
		return evProtectionCoverPremium;
	}
	public void setEvProtectionCoverPremium(String evProtectionCoverPremium) {
		this.evProtectionCoverPremium = evProtectionCoverPremium;
	}
	public String getEmergencyMedicalExpensesCover() {
		return emergencyMedicalExpensesCover;
	}
	public void setEmergencyMedicalExpensesCover(String emergencyMedicalExpensesCover) {
		this.emergencyMedicalExpensesCover = emergencyMedicalExpensesCover;
	}

}
