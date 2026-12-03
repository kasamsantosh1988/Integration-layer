/**
 * 
 */
package com.xerago.rsa.dto.goodsandpassengercaryying.response;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author rajadurai
 *
 */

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
    
    @JsonProperty("Description")
    private String Description;
    
    @JsonProperty("OD_PREMIUM")
    private OdPremium odPremium;
    
    @JsonProperty("LIABILITY")
    private Liability liability;
    
    @JsonProperty("SELECTED_ADDONS")
    private SelectedAddons selectedAddons;
    
    @JsonProperty("EMAIL")
    private String email;

    @JsonProperty("IGST")
    private String iGST;
    
    @JsonProperty("CGST")
    private String cGST;
    
    @JsonProperty("SGST")
    private String sGST;
    
    @JsonProperty("UTGST")
    private String utGST;
    
    @JsonProperty("TAX_TYPE")
    private String taxType;
    
    @JsonProperty("IDV")
    private String idv;
    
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
    
    @JsonProperty("IGST_Tp")
    private String iGST_Tp;
    
    @JsonProperty("CGST_Tp")
    private String cGST_Tp;
    
    @JsonProperty("SGST_Tp")
    private String sGST_Tp;
    
    @JsonProperty("UTGST_Tp")
    private String utGST_Tp;
    
    @JsonProperty("TECHNICAL_DISCOUNT")
    private String technicalDiscount;

    @JsonProperty("FINAL_DISCOUNT")
    private String finalDiscount; 

    @JsonProperty("KERALA_FLOOD_CESS")
    private String keralaFloodCess;
    
    @JsonProperty("MINIMUM_IDV")
    private Double minimumIDV;
    
    @JsonProperty("MAXIMUM_IDV")
    private Double maximumIDV;
    
    @JsonProperty("GVW_RANGE")
    private String gvwRange; 
    
    //DCM-384
  	@JsonProperty("USERNCB")
  	private String userNcb;
  	
  	@JsonProperty("SYSNCB")
  	private String sysNcb;
  	
  	@JsonProperty("TARIFF_RATE")
  	private String tariffRate;

  	@JsonProperty("COMPULSORY_DEDUCTIBLE")
  	private String compDeductible;

  	@JsonProperty("SELECTED_ADDON_RATES")
  	private SelectedAddonRates selectedAddonRates;

  	@JsonProperty("IGST_TP_Rate")
  	private BigDecimal igstTPRate;

  	@JsonProperty("CGST_TP_Rate")
  	private BigDecimal cgstTPRate;

  	@JsonProperty("SGST_TP_Rate")
  	private BigDecimal sgstTPRate;

  	@JsonProperty("UTGST_TP_Rate")
  	private BigDecimal utgstTPRate;

  	@JsonProperty("IGST_OD_Rate")
  	private BigDecimal igstODRate;

  	@JsonProperty("CGST_OD_Rate")
  	private BigDecimal cgstODRate;

  	@JsonProperty("SGST_OD_Rate")
  	private BigDecimal sgstODRate;

  	@JsonProperty("UTGST_OD_Rate")
  	private BigDecimal utgstODRate;

  	public String getiGST() {
		return iGST;
	}

	public void setiGST(String iGST) {
		this.iGST = iGST;
	}

	public String getcGST() {
		return cGST;
	}

	public void setcGST(String cGST) {
		this.cGST = cGST;
	}

	public String getsGST() {
		return sGST;
	}

	public void setsGST(String sGST) {
		this.sGST = sGST;
	}

	public String getUtGST() {
		return utGST;
	}

	public void setUtGST(String utGST) {
		this.utGST = utGST;
	}

	public String getTaxType() {
		return taxType;
	}

	public void setTaxType(String taxType) {
		this.taxType = taxType;
	}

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

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}
    	
	public String getIdv() {
		return idv;
	}

	public void setIdv(String idv) {
		this.idv = idv;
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

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getiGST_Tp() {
		return iGST_Tp;
	}

	public void setiGST_Tp(String iGST_Tp) {
		this.iGST_Tp = iGST_Tp;
	}

	public String getcGST_Tp() {
		return cGST_Tp;
	}

	public void setcGST_Tp(String cGST_Tp) {
		this.cGST_Tp = cGST_Tp;
	}

	public String getsGST_Tp() {
		return sGST_Tp;
	}

	public void setsGST_Tp(String sGST_Tp) {
		this.sGST_Tp = sGST_Tp;
	}

	public String getUtGST_Tp() {
		return utGST_Tp;
	}

	public void setUtGST_Tp(String utGST_Tp) {
		this.utGST_Tp = utGST_Tp;
	}

	public String getTechnicalDiscount() {
		return technicalDiscount;
	}

	public void setTechnicalDiscount(String technicalDiscount) {
		this.technicalDiscount = technicalDiscount;
	}

	public String getKeralaFloodCess() {
		return keralaFloodCess;
	}

	public void setKeralaFloodCess(String keralaFloodCess) {
		this.keralaFloodCess = keralaFloodCess;
	}
    public Double getMinimumIDV() {
		return minimumIDV;
	}

	public void setMinimumIDV(Double minimumIDV) {
		this.minimumIDV = minimumIDV;
	}

	public Double getMaximumIDV() {
		return maximumIDV;
	}

	public void setMaximumIDV(Double maximumIDV) {
		this.maximumIDV = maximumIDV;
	}
	
	public String getGvwRange() {
		return gvwRange;
	}

	public void setGvwRange(String gvwRange) {
		this.gvwRange = gvwRange;
	}

	public SelectedAddons getSelectedAddons() {
		return selectedAddons;
	}

	public void setSelectedAddons(SelectedAddons selectedAddons) {
		this.selectedAddons = selectedAddons;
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

	public BigDecimal getIgstTPRate() {
		return igstTPRate;
	}

	public void setIgstTPRate(BigDecimal igstTPRate) {
		this.igstTPRate = igstTPRate;
	}

	public BigDecimal getCgstTPRate() {
		return cgstTPRate;
	}

	public void setCgstTPRate(BigDecimal cgstTPRate) {
		this.cgstTPRate = cgstTPRate;
	}

	public BigDecimal getSgstTPRate() {
		return sgstTPRate;
	}

	public void setSgstTPRate(BigDecimal sgstTPRate) {
		this.sgstTPRate = sgstTPRate;
	}

	public BigDecimal getUtgstTPRate() {
		return utgstTPRate;
	}

	public void setUtgstTPRate(BigDecimal utgstTPRate) {
		this.utgstTPRate = utgstTPRate;
	}

	public BigDecimal getIgstODRate() {
		return igstODRate;
	}

	public void setIgstODRate(BigDecimal igstODRate) {
		this.igstODRate = igstODRate;
	}

	public BigDecimal getCgstODRate() {
		return cgstODRate;
	}

	public void setCgstODRate(BigDecimal cgstODRate) {
		this.cgstODRate = cgstODRate;
	}

	public BigDecimal getSgstODRate() {
		return sgstODRate;
	}

	public void setSgstODRate(BigDecimal sgstODRate) {
		this.sgstODRate = sgstODRate;
	}

	public BigDecimal getUtgstODRate() {
		return utgstODRate;
	}

	public void setUtgstODRate(BigDecimal utgstODRate) {
		this.utgstODRate = utgstODRate;
	}

}
