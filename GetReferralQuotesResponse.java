package com.xerago.rsa.dto.privatecar.response;

import java.math.BigDecimal;
import java.util.Date;

import io.swagger.annotations.ApiModelProperty;

public class GetReferralQuotesResponse {
	
	private String product;
	private String agentId;
	private String quoteId;
	private BigDecimal technicalDiscount;
	private BigDecimal addlDiscount;
	private BigDecimal originalIdv;
	private BigDecimal modifiedIdv;
	private Byte deviationPercent;
	private String make;
	private String model;
	private BigDecimal premium;
	private int yearOfManufacture;
	private String previousPolicyExpDate;
	private int vehicleAge;
	//@ApiModelProperty(value = "Possible values are 1st Owner,2nd Owner,3rd Owner and Other Than Above", required = false, example = "1st Owner")
	private String ownerSerialNumber;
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
	
	public BigDecimal getTechnicalDiscount() {
		return technicalDiscount;
	}
	public void setTechnicalDiscount(BigDecimal technicalDiscount) {
		this.technicalDiscount = technicalDiscount;
	}
	
	public BigDecimal getAddlDiscount() {
		return addlDiscount;
	}
	public void setAddlDiscount(BigDecimal addlDiscount) {
		this.addlDiscount = addlDiscount;
	}
	public BigDecimal getOriginalIdv() {
		return originalIdv;
	}
	public void setOriginalIdv(BigDecimal originalIdv) {
		this.originalIdv = originalIdv;
	}
	public BigDecimal getModifiedIdv() {
		return modifiedIdv;
	}
	public void setModifiedIdv(BigDecimal modifiedIdv) {
		this.modifiedIdv = modifiedIdv;
	}
	public Byte getDeviationPercent() {
		return deviationPercent;
	}
	public void setDeviationPercent(Byte deviationPercent) {
		this.deviationPercent = deviationPercent;
	}
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public BigDecimal getPremium() {
		return premium;
	}
	public void setPremium(BigDecimal premium) {
		this.premium = premium;
	}
	public int getYearOfManufacture() {
		return yearOfManufacture;
	}
	public void setYearOfManufacture(int yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}
	public String getPreviousPolicyExpDate() {
		return previousPolicyExpDate;
	}
	public void setPreviousPolicyExpDate(String previousPolicyExpDate) {
		this.previousPolicyExpDate = previousPolicyExpDate;
	}
	public int getVehicleAge() {
		return vehicleAge;
	}
	public void setVehicleAge(int vehicleAge) {
		this.vehicleAge = vehicleAge;
	}
	public String getOwnerSerialNumber() {
		return ownerSerialNumber;
	}
	public void setOwnerSerialNumber(String ownerSerialNumber) {
		this.ownerSerialNumber = ownerSerialNumber;
	}

	
	
	

}
