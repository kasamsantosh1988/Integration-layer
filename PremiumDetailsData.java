/**
 * 
 */
package com.xerago.rsa.dto.privatecar.response;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * @author rajadurai
 *
 */

@JsonPropertyOrder({ "grossPremium", "premiumWithoutCovers", "odPremium", "liability", "packagePremium", "premium",
		"quoteId", "serviceTax", "ecess", "krishiCess", "policyStartDate", "policyExpiryDate", "versionNo", "userId",
		"clientCode", "email", "description", "descriptions", "descriptions", "IDV", "IDV2Year", "IDV3Year", "userNcb",
		"sysNcb", "selectedAddons", "tariffRate", "selectedAddonRates","finalDiscount","compDeductible" })
public class PremiumDetailsData {
	
	@JsonProperty("GROSS_PREMIUM")
	private String grossPremium;
	
	@JsonProperty("USER_ID")
    private String userId;
    
    @JsonProperty("NET_PREMIUM")
    private String netPremium;
    
    @JsonProperty("PREMIUM_WITHOUT_COVERS")
    private String premiumWithoutCovers;
    
    @JsonProperty("QUOTE_ID")
    private String quoteId;
    
    @JsonProperty("PACKAGE_PREMIUM")
    private String packagePremium;
    
    @JsonProperty("PREMIUM")
    private String premium;
    
    @JsonProperty("SERVICETAX")
    private String serviceTax;
    
    @JsonProperty("ECESS")
    private String ecess;
    
    @JsonProperty("KRISHI_CESS")
    private String krishiCess;
    
    @JsonProperty("POLICY_START_DATE")
    private String policyStartDate;
    
    @JsonProperty("POLICY_EXPIRY_DATE")
    private String policyExpiryDate;
    
    @JsonProperty("CLIENTCODE")
    private String clientCode;
    
    @JsonProperty("VERSION_NO")
    private String versionNo;
    
    private String description;
    
    @JsonProperty("Description")
    private String descriptions;
    
    @JsonProperty("OD_PREMIUM")
    private OdPremium odPremium;
    
    @JsonProperty("LIABILITY")
    private Liability liability;
    
    @JsonProperty("SELECTED_ADDONS")
    private SelectedAddons selectedAddons;
    
    @JsonProperty("EMAIL")
    private String email;
    
    @JsonProperty("TAX_TYPE")
	private String taxType;
	    
    @JsonProperty("IGST")
	private String igst;
    
    @JsonProperty("CGST")
	private String cgst;
    
    @JsonProperty("SGST")
	private String sgst;
    
    @JsonProperty("UTGST")
	private String utgst;
    
    @JsonProperty("IDV")
    private String idv;
    
    @JsonProperty("IDV2Year")
    private String idv2Year;
    
    @JsonProperty("IDV3Year")
    private String idv3Year;
	
	@JsonProperty("TECHNICAL_DISCOUNT")
	private String technicalDiscount;

	@JsonProperty("FINAL_DISCOUNT")
	private String finalDiscount;

	@JsonProperty("POLICY_NUMBER")
    private String policyNumber;
    
    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy HH:mm:ss")
    @JsonProperty("BUY_DATE")
	private Date buyDate;
	
    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy")
    @JsonProperty("INCEPTION_DATE")
	private Date inceptionDate;
	
    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy")
    @JsonProperty("EXPIRY_DATE")
	private Date expiryDate;
	
    @JsonProperty("POLICY_DOWNLOAD_LINK")
	private String policyDownloadLink;
	
    @JsonProperty("PREMIUM_PAID")
    private String premiumPaid;
    
    @JsonProperty("LIABILITY_PREMIUM")
    private double liabilityPremium;
    
    @JsonProperty("BUNDLE_PREMIUM")
    private double bundlePremium;
    
    @JsonProperty("COMPREHENSIVE_PREMIUM")
    private double comprehensivePremium;
    
    @JsonProperty("CAR_PREMIUM")
    private double carPremium;
    
    
    @JsonProperty("OD_START_DATE")
    private String ownDamageStartDate;
    
    @JsonProperty("OD_EXPIRY_DATE")
    private String ownDamageExpiryDate;
    
    @JsonProperty("STANDALONE_OD_FOR_1YEAR")
    private Double standaloneOdFor1Year;
    
    @JsonProperty("STANDALONE_OD_FOR_2YEAR")
    private Double standaloneOdFor2Year;
    
    @JsonProperty("STANDALONE_OD_FOR_3YEAR")
    private Double standaloneOdFor3Year;
    
    @JsonProperty("KERALA_FLOOD_CESS")
	private String keralaFloodCess;
	
    @JsonProperty("MINIMUM_IDV")
    private String minimumIDV;
    
    @JsonProperty("MAXIMUM_IDV")
    private String maximumIDV;
	
	@JsonProperty("CALCULATED_NCB_PERCENTAGE")
    private String ncb;
	
	@JsonProperty("VEHICLE_AGE")
	private String vehicleAge;
	
	//DCM-384
	@JsonProperty("USERNCB")
	private String userNcb;
	
	@JsonProperty("SYSNCB")
	private String sysNcb;
	
	@JsonProperty("FUEL_TYPe")
	private String fuelType;
	
	@JsonProperty("TARIFF_RATE")
	private String tariffRate;

	@JsonProperty("COMPULSORY_DEDUCTIBLE")
	private String compDeductible;

	@JsonProperty("SELECTED_ADDON_RATES")
	private SelectedAddonRates selectedAddonRates;
	
	public String getGrossPremium() {
		return grossPremium;
	}

	public void setGrossPremium(String grossPremium) {
		this.grossPremium = grossPremium;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getNetPremium() {
		return netPremium;
	}

	public void setNetPremium(String netPremium) {
		this.netPremium = netPremium;
	}

	public String getPremiumWithoutCovers() {
		return premiumWithoutCovers;
	}

	public void setPremiumWithoutCovers(String premiumWithoutCovers) {
		this.premiumWithoutCovers = premiumWithoutCovers;
	}

	public String getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(String quoteId) {
		this.quoteId = quoteId;
	}

	public String getPackagePremium() {
		return packagePremium;
	}

	public void setPackagePremium(String packagePremium) {
		this.packagePremium = packagePremium;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(String serviceTax) {
		this.serviceTax = serviceTax;
	}

	public String getEcess() {
		return ecess;
	}

	public void setEcess(String ecess) {
		this.ecess = ecess;
	}

	public String getKrishiCess() {
		return krishiCess;
	}

	public void setKrishiCess(String krishiCess) {
		this.krishiCess = krishiCess;
	}

	public String getPolicyStartDate() {
		return policyStartDate;
	}

	public void setPolicyStartDate(String policyStartDate) {
		this.policyStartDate = policyStartDate;
	}

	public String getPolicyExpiryDate() {
		return policyExpiryDate;
	}

	public void setPolicyExpiryDate(String policyExpiryDate) {
		this.policyExpiryDate = policyExpiryDate;
	}

	public String getClientCode() {
		return clientCode;
	}

	public void setClientCode(String clientCode) {
		this.clientCode = clientCode;
	}

	public String getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getDescriptions() {
		return descriptions;
	}

	public void setDescriptions(String descriptions) {
		this.descriptions = descriptions;
	}

	public OdPremium getOdPremium() {
		return odPremium;
	}

	public void setOdPremium(OdPremium odPremium) {
		this.odPremium = odPremium;
	}

	public Liability getLiability() {
		return liability;
	}

	public void setLiability(Liability liability) {
		this.liability = liability;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
    
	public String getTaxType() {
		return taxType;
	}
	public void setTaxType(String taxType) {
		this.taxType = taxType;
	}
	public String getIgst() {
		return igst;
	}
	public void setIgst(String igst) {
		this.igst = igst;
	}
	public String getCgst() {
		return cgst;
	}
	public void setCgst(String cgst) {
		this.cgst = cgst;
	}
	public String getSgst() {
		return sgst;
	}
	public void setSgst(String sgst) {
		this.sgst = sgst;
	}
	public String getUtgst() {
		return utgst;
	}
	public void setUtgst(String utgst) {
		this.utgst = utgst;
	}

	public String getIdv() {
		return idv;
	}

	public void setIdv(String idv) {
		this.idv = idv;
	}

	public String getTechnicalDiscount() {
		return technicalDiscount;
	}

	public void setTechnicalDiscount(String technicalDiscount) {
		this.technicalDiscount = technicalDiscount;
	}

	public String getIdv2Year() {
		return idv2Year;
	}

	public void setIdv2Year(String idv2Year) {
		this.idv2Year = idv2Year;
	}

	public String getIdv3Year() {
		return idv3Year;
	}

	public void setIdv3Year(String idv3Year) {
		this.idv3Year = idv3Year;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public Date getBuyDate() {
		return buyDate;
	}

	public void setBuyDate(Date buyDate) {
		this.buyDate = buyDate;
	}

	public Date getInceptionDate() {
		return inceptionDate;
	}

	public void setInceptionDate(Date inceptionDate) {
		this.inceptionDate = inceptionDate;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getPolicyDownloadLink() {
		return policyDownloadLink;
	}

	public void setPolicyDownloadLink(String policyDownloadLink) {
		this.policyDownloadLink = policyDownloadLink;
	}

	public String getPremiumPaid() {
		return premiumPaid;
	}

	public void setPremiumPaid(String premiumPaid) {
		this.premiumPaid = premiumPaid;
	}

	

	public double getLiabilityPremium() {
		return liabilityPremium;
	}

	public void setLiabilityPremium(double liabilityPremium) {
		this.liabilityPremium = liabilityPremium;
	}

	public double getBundlePremium() {
		return bundlePremium;
	}

	public void setBundlePremium(double bundlePremium) {
		this.bundlePremium = bundlePremium;
	}

	public double getComprehensivePremium() {
		return comprehensivePremium;
	}

	public void setComprehensivePremium(double comprehensivePremium) {
		this.comprehensivePremium = comprehensivePremium;
	}

	public double getCarPremium() {
		return carPremium;
	}

	public void setCarPremium(double carPremium) {
		this.carPremium = carPremium;
	}

	public String getOwnDamageStartDate() {
		return ownDamageStartDate;
	}

	public void setOwnDamageStartDate(String ownDamageStartDate) {
		this.ownDamageStartDate = ownDamageStartDate;
	}

	public String getOwnDamageExpiryDate() {
		return ownDamageExpiryDate;
	}

	public void setOwnDamageExpiryDate(String ownDamageExpiryDate) {
		this.ownDamageExpiryDate = ownDamageExpiryDate;
	}

	public Double getStandaloneOdFor1Year() {
		return standaloneOdFor1Year;
	}

	public void setStandaloneOdFor1Year(Double standaloneOdFor1Year) {
		this.standaloneOdFor1Year = standaloneOdFor1Year;
	}

	public Double getStandaloneOdFor2Year() {
		return standaloneOdFor2Year;
	}

	public void setStandaloneOdFor2Year(Double standaloneOdFor2Year) {
		this.standaloneOdFor2Year = standaloneOdFor2Year;
	}

	public Double getStandaloneOdFor3Year() {
		return standaloneOdFor3Year;
	}

	public void setStandaloneOdFor3Year(Double standaloneOdFor3Year) {
		this.standaloneOdFor3Year = standaloneOdFor3Year;
	}

	public String getKeralaFloodCess() {
		return keralaFloodCess;
	}

	public void setKeralaFloodCess(String keralaFloodCess) {
		this.keralaFloodCess = keralaFloodCess;
	}

	public String getMinimumIDV() {
		return minimumIDV;
	}

	public void setMinimumIDV(String minimumIDV) {
		this.minimumIDV = minimumIDV;
	}

	public String getMaximumIDV() {
		return maximumIDV;
	}

	public void setMaximumIDV(String maximumIDV) {
		this.maximumIDV = maximumIDV;
	}
	
	public String getNcb() {
        return ncb;
    }

    public void setNcb(String ncb) {
        this.ncb = ncb;
    }

    public String getVehicleAge() {
		return vehicleAge;
	}

	public void setVehicleAge(String vehicleAge) {
		this.vehicleAge = vehicleAge;
	}

	public String getUserNcb() {
		return userNcb;
	}

	public void setUserNcb(String userNcb) {
		this.userNcb = userNcb;
	}

	public String getSysNcb() {
		return sysNcb;
	}

	public void setSysNcb(String sysNcb) {
		this.sysNcb = sysNcb;
	}
	
	public SelectedAddons getSelectedAddons() {
		return selectedAddons;
	}

	public void setSelectedAddons(SelectedAddons selectedAddons) {
		this.selectedAddons = selectedAddons;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public String getTariffRate() {
		return tariffRate;
	}

	public void setTariffRate(String tariffRate) {
		this.tariffRate = tariffRate;
	}

	public SelectedAddonRates getSelectedAddonRates() {
		return selectedAddonRates;
	}

	public void setSelectedAddonRates(SelectedAddonRates selectedAddonRates) {
		this.selectedAddonRates = selectedAddonRates;
	}

	public String getCompDeductible() {
		return compDeductible;
	}

	public void setCompDeductible(String compDeductible) {
		this.compDeductible = compDeductible;
	}

	public String getFinalDiscount() {
		return finalDiscount;
	}

	public void setFinalDiscount(String finalDiscount) {
		this.finalDiscount = finalDiscount;
	}
}
