package com.xerago.rsa.dto.goodsandpassengercaryying.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Liability {

	@JsonProperty("BASIC_PREMIUM_INCLUDING_PREMIUM_FOR_TPPD")
	private String basicPremiumIncludingPremiumForTppd;

	@JsonProperty("TRAILER_LIABILITY_ONLY")
	private String trailerTpPremium;

	@JsonProperty("DEATH_ONLY_COVER")
	private String deathOnlyPremium;

	@JsonProperty("HOSPITALIZATION_COVER")
	private String hospitalizationPremium;

	@JsonProperty("BI_FUEL_KIT_CNG")
	private String biFuelKitCng;

	@JsonProperty("PERSONAL_ACCIDENT_BENEFITS")
	private String personalAccidentBenefits;

	@JsonProperty("UNDER_SECTION_III_OWNER_DRIVER")
	private String underSectionIIIOwnerDriver;

	@JsonProperty("UNNAMED_PASSENGRS")
	private String unnamedPassengrs;

	@JsonProperty("PA_COVER_TO_PAID_DRIVER")
	private String paCoverToPaidDriver;

	@JsonProperty("TO_PAID_DRIVERS")
	private String toPaidDrivers;

	@JsonProperty("TO_EMPLOYESES")
	private String toEmployeses;

	@JsonProperty("TOTAL_LIABILITY_PREMIUM")
	private String totalLiabilityPremium;

	@JsonProperty("LEGALLIABILITY_TO_PASSENGERS")
	private String legalliability_to_passengers;

	@JsonProperty("TPPDStatutoryDiscount")
	private String tppdStatutoryDiscount;

	@JsonProperty("LLDriverConductorCleaner")
	private String llDriverConductorCleaner;

	@JsonProperty("INDEMNITYTOHIRER")
	private String indemnitytoHirer;

	@JsonProperty("TP_GEO_EXTENSION")
	private String tpGeoExtension;

	@JsonProperty("HIRE_OR_REWARD_TP_PREMIUM")
	private String hireOrRewardTpPremium;
	
	@JsonProperty("TP_LIABILITY_TO_COOLIES")
	private String tpLiablityToCoolies;
	
	@JsonProperty("ENHANCED_PA_PAID_DRIVER")
	private String enhancedPACoverForPaidDriver;
	
	@JsonProperty("ENHANCED_PA_OWNER_DRIVER")
	private String enhancedCpa;

	@JsonProperty("NFPP_TO_EMPLOYEES")
	private String nfppToEmployees;

	@JsonProperty("NFPP_TO_NON_EMPLOYEES")
	private String nfppToNonEmployees;

	@JsonProperty("USAGE_OF_COMMERCIAL_AND_PRIVATE_PURPOSE_TP")
	private String usageOfCommercialandPrivatePurposeTp;

	public String getTppdStatutoryDiscount() {
		return tppdStatutoryDiscount;
	}

	public void setTppdStatutoryDiscount(String tppdStatutoryDiscount) {
		this.tppdStatutoryDiscount = tppdStatutoryDiscount;
	}

	public String getLlDriverConductorCleaner() {
		return llDriverConductorCleaner;
	}

	public void setLlDriverConductorCleaner(String llDriverConductorCleaner) {
		this.llDriverConductorCleaner = llDriverConductorCleaner;
	}

	public String getBasicPremiumIncludingPremiumForTppd() {
		return basicPremiumIncludingPremiumForTppd;
	}

	public void setBasicPremiumIncludingPremiumForTppd(String basicPremiumIncludingPremiumForTppd) {
		this.basicPremiumIncludingPremiumForTppd = basicPremiumIncludingPremiumForTppd;
	}

	public String getBiFuelKitCng() {
		return biFuelKitCng;
	}

	public void setBiFuelKitCng(String biFuelKitCng) {
		this.biFuelKitCng = biFuelKitCng;
	}

	public String getPersonalAccidentBenefits() {
		return personalAccidentBenefits;
	}

	public void setPersonalAccidentBenefits(String personalAccidentBenefits) {
		this.personalAccidentBenefits = personalAccidentBenefits;
	}

	public String getUnderSectionIIIOwnerDriver() {
		return underSectionIIIOwnerDriver;
	}

	public void setUnderSectionIIIOwnerDriver(String underSectionIIIOwnerDriver) {
		this.underSectionIIIOwnerDriver = underSectionIIIOwnerDriver;
	}

	public String getUnnamedPassengrs() {
		return unnamedPassengrs;
	}

	public void setUnnamedPassengrs(String unnamedPassengrs) {
		this.unnamedPassengrs = unnamedPassengrs;
	}

	public String getPaCoverToPaidDriver() {
		return paCoverToPaidDriver;
	}

	public void setPaCoverToPaidDriver(String paCoverToPaidDriver) {
		this.paCoverToPaidDriver = paCoverToPaidDriver;
	}

	public String getToPaidDrivers() {
		return toPaidDrivers;
	}

	public void setToPaidDrivers(String toPaidDrivers) {
		this.toPaidDrivers = toPaidDrivers;
	}

	public String getToEmployeses() {
		return toEmployeses;
	}

	public void setToEmployeses(String toEmployeses) {
		this.toEmployeses = toEmployeses;
	}

	public String getTotalLiabilityPremium() {
		return totalLiabilityPremium;
	}

	public void setTotalLiabilityPremium(String totalLiabilityPremium) {
		this.totalLiabilityPremium = totalLiabilityPremium;
	}

	public String getLegalliability_to_passengers() {
		return legalliability_to_passengers;
	}

	public void setLegalliability_to_passengers(String legalliability_to_passengers) {
		this.legalliability_to_passengers = legalliability_to_passengers;
	}

	public String getIndemnitytoHirer() {
		return indemnitytoHirer;
	}

	public void setIndemnitytoHirer(String indemnitytoHirer) {
		this.indemnitytoHirer = indemnitytoHirer;
	}

	public String getTpGeoExtension() {
		return tpGeoExtension;
	}

	public void setTpGeoExtension(String tpGeoExtension) {
		this.tpGeoExtension = tpGeoExtension;
	}

	public String getTrailerTpPremium() {
		return trailerTpPremium;
	}

	public void setTrailerTpPremium(String trailerTpPremium) {
		this.trailerTpPremium = trailerTpPremium;
	}

	public String getDeathOnlyPremium() {
		return deathOnlyPremium;
	}

	public void setDeathOnlyPremium(String deathOnlyPremium) {
		this.deathOnlyPremium = deathOnlyPremium;
	}

	public String getHospitalizationPremium() {
		return hospitalizationPremium;
	}

	public void setHospitalizationPremium(String hospitalizationPremium) {
		this.hospitalizationPremium = hospitalizationPremium;
	}

	public String getHireOrRewardTpPremium() {
		return hireOrRewardTpPremium;
	}

	public void setHireOrRewardTpPremium(String hireOrRewardTpPremium) {
		this.hireOrRewardTpPremium = hireOrRewardTpPremium;
	}

	public String getTpLiablityToCoolies() {
		return tpLiablityToCoolies;
	}

	public void setTpLiablityToCoolies(String tpLiablityToCoolies) {
		this.tpLiablityToCoolies = tpLiablityToCoolies;
	}

	public String getEnhancedPACoverForPaidDriver() {
		return enhancedPACoverForPaidDriver;
	}

	public void setEnhancedPACoverForPaidDriver(String enhancedPACoverForPaidDriver) {
		this.enhancedPACoverForPaidDriver = enhancedPACoverForPaidDriver;
	}

	public String getEnhancedCpa() {
		return enhancedCpa;
	}

	public void setEnhancedCpa(String enhancedCpa) {
		this.enhancedCpa = enhancedCpa;
	}

	public String getNfppToEmployees() {
		return nfppToEmployees;
	}

	public void setNfppToEmployees(String nfppToEmployees) {
		this.nfppToEmployees = nfppToEmployees;
	}

	public String getNfppToNonEmployees() {
		return nfppToNonEmployees;
	}

	public void setNfppToNonEmployees(String nfppToNonEmployees) {
		this.nfppToNonEmployees = nfppToNonEmployees;
	}

	public String getUsageOfCommercialandPrivatePurposeTp() {
		return usageOfCommercialandPrivatePurposeTp;
	}

	public void setUsageOfCommercialandPrivatePurposeTp(String usageOfCommercialandPrivatePurposeTp) {
		this.usageOfCommercialandPrivatePurposeTp = usageOfCommercialandPrivatePurposeTp;
	}

}
