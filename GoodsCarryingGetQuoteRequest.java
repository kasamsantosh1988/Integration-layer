package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class GoodsCarryingGetQuoteRequest {
	
	@ApiModelProperty(value = "Vehicle Registration Number", required = true, example = "")
	private String registrationNumber;

	@ApiModelProperty(value = "Vehicle Year Of Manufacture", required = true, example = "2015")
	private String yearOfManufacture;
	
	@ApiModelProperty(value = "Vehicle Car Registered City", required = true, example = "AKOLA")
	private String carRegisteredCity;
	
	@ApiModelProperty(value = "Date of Purchase DD", required = true, example = "02")
	private String dop_dd;
	
	@ApiModelProperty(value = "Date of Purchase MM", required = true, example = "06")
	private String dop_mm;
	
	@ApiModelProperty(value = "Date of Purchase YY", required = true, example = "2015")
	private String dop_yy;
	
	@ApiModelProperty(value = "Vehicle Previous Policy Expiry DD", required = true, example = "15")
	private String ppe_dd;
	
	@ApiModelProperty(value = "Vehicle Previous Policy Expiry MM", required = true, example = "09")
	private String ppe_mm;
	
	@ApiModelProperty(value = "Vehicle Previous Policy Expiry YY", required = true, example = "2017")
	private String ppe_yy;
	
	@ApiModelProperty(value = "Vehicle Manufacturer Name", required = true, example = "TATA MOTORS LTD.")
	private String vehicleManufacturerName;
	
	@ApiModelProperty(value = "Vehicle Model Code", required = true, example = "GCTT55")
	private String vehicleModelCode;
	
	@ApiModelProperty(value = "Vehicle Engine Capacity Amount", required = true, example = "2 TONNS")
	private String engineCapacityAmount;
	
	@ApiModelProperty(value = "Vehicle Usage Type", required = true, example = "Commercial")
	private String usageType;
	
	@ApiModelProperty(value = "User First Name", required = true, example = "xyz")
	private String strFirstName;
	
	@ApiModelProperty(value = "User Email", required = true, example = "rsaswaggertest@gmail.com")
	private String strEmail;
	
	@ApiModelProperty(value = "User Mobile Number", required = true, example = "9500022175")
	private String strMobileNo;
	
	@ApiModelProperty(value = "Is VGC are not. If 'true' VGC", required = true, example = "true")
	private String isVGC;
	
	@ApiModelProperty(value = "Vehicle Sub Line", required = true, example = "VGC")
	private String vehicleSubLine;
	
	@ApiModelProperty(value = "User ID", required = true, example = "")
	private String userID;
	
	@ApiModelProperty(value = "User Title", required = true, example = "Mr")
	private String strTitle;
	
	@ApiModelProperty(value = "Agent Id", required = true, example = "RSAI")
	private String agentId;
	
	@ApiModelProperty(value = "Partner Name", required = true, example = "RSAI")
	private String partner;
	
	@ApiModelProperty(value = "Product Name", required = true, example = "RolloverCar")
	private String ProductName;
	
	@ApiModelProperty(value = "Date Of Birth", required = true, example = "")
	private String dateOfBirth;
	
	@ApiModelProperty(value = "Vehicle Registration Date", required = true, example = "02/06/2015")
	private String vehicleregDate;
	
	@ApiModelProperty(value = "Vehicle Previous Policy Expiry Date", required = true, example = "15/09/2017")
	private String previousPolicyExpiryDate;
	
	@ApiModelProperty(value = "Is Previous Policy Holder", required = true, example = "false")
	private String isPreviousPolicyHolder;
	
	@ApiModelProperty(value = "Vehicle Registered In The Name Of", required = true, example = "Individual")
	private String vehicleRegisteredInTheNameOf;
	
	@ApiModelProperty(value = "Is Bi Fuel Kit", required = true, example = "No")
	private String isBiFuelKit;
	
	@ApiModelProperty(value = "Vehicle Registration region", required = true, example = "West Region")
	private String region;
	
	@ApiModelProperty(value = "Process that to be done", required = true, example = "getAQuote")
	private String process;
	
//	@ApiModelProperty(value = "Vehicle Registration Number", required = true, example = "")
//	private String reqType;=JSON
//	
//	@ApiModelProperty(value = "Vehicle Registration Number", required = true, example = "")
//	private String respType;=JSON
	
	@ApiModelProperty(value = "apikey", required = true, example = "310ZQmv/bYJMYrWQ1iYa7s43084=")
	private String apikey;
	
	@ApiModelProperty(value = "Search Engine", required = true, example = "")
	private String SearchEngine;
	
	@ApiModelProperty(value = "Client Name", required = true, example = "")
	private String ClientName;
	
	@ApiModelProperty(value = "Campaign", required = true, example = "")
	private String Campaign;
	
	@ApiModelProperty(value = "Advertisement group", required = true, example = "")
	private String Adgroup;
	
	@ApiModelProperty(value = "Search Vs Content", required = true, example = "")
	private String Search_Vs_Content;
	
	@ApiModelProperty(value = "Keyword", required = true, example = "")
	private String Keyword;
	
	@ApiModelProperty(value = "Referer", required = true, example = "")
	private String referer;
	
	@ApiModelProperty(value = "Product", required = true, example = "")
	private String Product;
	
	@ApiModelProperty(value = "Campaign Name", required = true, example = "")
	private String campaignname;
	
	@ApiModelProperty(value = "Lead Type", required = true, example = "")
	private String LeadType;
	
	@ApiModelProperty(value = "GCLID", required = true, example = "")
	private String gclid;
	
	@ApiModelProperty(value = "Browser Cookies", required = true, example = "")
	private String browserCookies;
	
	@ApiModelProperty(value = "Client Code", required = true, example = "")
	private String clientCode;
	
	@ApiModelProperty(value = "Is New User", required = true, example = "")
	private String isNewUser;
	
	@ApiModelProperty(value = "User Name", required = true, example = "")
	private String userName;
	
	@ApiModelProperty(value = "Password", required = true, example = "")
	private String password;
	
	@ApiModelProperty(value = "Password Resetted", required = true, example = "")
	private String passwordresetted;
	
	@ApiModelProperty(value = "user First Name", required = true, example = "")
	private String userFName;
	
	@ApiModelProperty(value = "Year Of Manufacture1", required = true, example = "")
	private String yearOfManufacture1;
	
	@ApiModelProperty(value = "Car Registered City1", required = true, example = "")
	private String carRegisteredCity1;
	
	@ApiModelProperty(value = "Date of Purchase DD1", required = true, example = "")
	private String dop_dd1;
	
	@ApiModelProperty(value = "Date of Purchase MM1", required = true, example = "")
	private String dop_mm1;
	
	@ApiModelProperty(value = "Date of Purchase YY1", required = true, example = "")
	private String dop_yy1;
	
	@ApiModelProperty(value = "Vehicle Manufacturer Name1", required = true, example = "")
	private String vehicleManufacturerName1;
	
	@ApiModelProperty(value = "Vehicle Model Code1", required = true, example = "")
	private String vehicleModelCode1;
	
	@ApiModelProperty(value = "User First Name1", required = true, example = "")
	private String userfName1;
	

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public String getYearOfManufacture() {
		return yearOfManufacture;
	}

	public void setYearOfManufacture(String yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}

	public String getCarRegisteredCity() {
		return carRegisteredCity;
	}

	public void setCarRegisteredCity(String carRegisteredCity) {
		this.carRegisteredCity = carRegisteredCity;
	}

	public String getDop_dd() {
		return dop_dd;
	}

	public void setDop_dd(String dop_dd) {
		this.dop_dd = dop_dd;
	}

	public String getDop_mm() {
		return dop_mm;
	}

	public void setDop_mm(String dop_mm) {
		this.dop_mm = dop_mm;
	}

	public String getDop_yy() {
		return dop_yy;
	}

	public void setDop_yy(String dop_yy) {
		this.dop_yy = dop_yy;
	}

	public String getPpe_dd() {
		return ppe_dd;
	}

	public void setPpe_dd(String ppe_dd) {
		this.ppe_dd = ppe_dd;
	}

	public String getPpe_mm() {
		return ppe_mm;
	}

	public void setPpe_mm(String ppe_mm) {
		this.ppe_mm = ppe_mm;
	}

	public String getPpe_yy() {
		return ppe_yy;
	}

	public void setPpe_yy(String ppe_yy) {
		this.ppe_yy = ppe_yy;
	}

	public String getVehicleManufacturerName() {
		return vehicleManufacturerName;
	}

	public void setVehicleManufacturerName(String vehicleManufacturerName) {
		this.vehicleManufacturerName = vehicleManufacturerName;
	}

	public String getVehicleModelCode() {
		return vehicleModelCode;
	}

	public void setVehicleModelCode(String vehicleModelCode) {
		this.vehicleModelCode = vehicleModelCode;
	}

	public String getEngineCapacityAmount() {
		return engineCapacityAmount;
	}

	public void setEngineCapacityAmount(String engineCapacityAmount) {
		this.engineCapacityAmount = engineCapacityAmount;
	}

	public String getUsageType() {
		return usageType;
	}

	public void setUsageType(String usageType) {
		this.usageType = usageType;
	}

	public String getStrFirstName() {
		return strFirstName;
	}

	public void setStrFirstName(String strFirstName) {
		this.strFirstName = strFirstName;
	}

	public String getStrEmail() {
		return strEmail;
	}

	public void setStrEmail(String strEmail) {
		this.strEmail = strEmail;
	}

	public String getStrMobileNo() {
		return strMobileNo;
	}

	public void setStrMobileNo(String strMobileNo) {
		this.strMobileNo = strMobileNo;
	}

	public String getIsVGC() {
		return isVGC;
	}

	public void setIsVGC(String isVGC) {
		this.isVGC = isVGC;
	}

	public String getVehicleSubLine() {
		return vehicleSubLine;
	}

	public void setVehicleSubLine(String vehicleSubLine) {
		this.vehicleSubLine = vehicleSubLine;
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getStrTitle() {
		return strTitle;
	}

	public void setStrTitle(String strTitle) {
		this.strTitle = strTitle;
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

	public String getProductName() {
		return ProductName;
	}

	public void setProductName(String productName) {
		ProductName = productName;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getVehicleregDate() {
		return vehicleregDate;
	}

	public void setVehicleregDate(String vehicleregDate) {
		this.vehicleregDate = vehicleregDate;
	}

	public String getPreviousPolicyExpiryDate() {
		return previousPolicyExpiryDate;
	}

	public void setPreviousPolicyExpiryDate(String previousPolicyExpiryDate) {
		this.previousPolicyExpiryDate = previousPolicyExpiryDate;
	}

	public String getIsPreviousPolicyHolder() {
		return isPreviousPolicyHolder;
	}

	public void setIsPreviousPolicyHolder(String isPreviousPolicyHolder) {
		this.isPreviousPolicyHolder = isPreviousPolicyHolder;
	}

	public String getVehicleRegisteredInTheNameOf() {
		return vehicleRegisteredInTheNameOf;
	}

	public void setVehicleRegisteredInTheNameOf(String vehicleRegisteredInTheNameOf) {
		this.vehicleRegisteredInTheNameOf = vehicleRegisteredInTheNameOf;
	}

	public String getIsBiFuelKit() {
		return isBiFuelKit;
	}

	public void setIsBiFuelKit(String isBiFuelKit) {
		this.isBiFuelKit = isBiFuelKit;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getProcess() {
		return process;
	}

	public void setProcess(String process) {
		this.process = process;
	}

	public String getApikey() {
		return apikey;
	}

	public void setApikey(String apikey) {
		this.apikey = apikey;
	}
	
	public String getSearchEngine() {
		return SearchEngine;
	}

	public void setSearchEngine(String searchEngine) {
		SearchEngine = searchEngine;
	}

	public String getClientName() {
		return ClientName;
	}

	public void setClientName(String clientName) {
		ClientName = clientName;
	}

	public String getCampaign() {
		return Campaign;
	}

	public void setCampaign(String campaign) {
		Campaign = campaign;
	}

	public String getAdgroup() {
		return Adgroup;
	}

	public void setAdgroup(String adgroup) {
		Adgroup = adgroup;
	}

	public String getSearch_Vs_Content() {
		return Search_Vs_Content;
	}

	public void setSearch_Vs_Content(String search_Vs_Content) {
		Search_Vs_Content = search_Vs_Content;
	}

	public String getKeyword() {
		return Keyword;
	}

	public void setKeyword(String keyword) {
		Keyword = keyword;
	}

	public String getReferer() {
		return referer;
	}

	public void setReferer(String referer) {
		this.referer = referer;
	}

	public String getProduct() {
		return Product;
	}

	public void setProduct(String product) {
		Product = product;
	}

	public String getCampaignname() {
		return campaignname;
	}

	public void setCampaignname(String campaignname) {
		this.campaignname = campaignname;
	}

	public String getLeadType() {
		return LeadType;
	}

	public void setLeadType(String leadType) {
		LeadType = leadType;
	}

	public String getGclid() {
		return gclid;
	}

	public void setGclid(String gclid) {
		this.gclid = gclid;
	}

	public String getBrowserCookies() {
		return browserCookies;
	}

	public void setBrowserCookies(String browserCookies) {
		this.browserCookies = browserCookies;
	}

	public String getClientCode() {
		return clientCode;
	}

	public void setClientCode(String clientCode) {
		this.clientCode = clientCode;
	}

	public String getIsNewUser() {
		return isNewUser;
	}

	public void setIsNewUser(String isNewUser) {
		this.isNewUser = isNewUser;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPasswordresetted() {
		return passwordresetted;
	}

	public void setPasswordresetted(String passwordresetted) {
		this.passwordresetted = passwordresetted;
	}

	public String getUserFName() {
		return userFName;
	}

	public void setUserFName(String userFName) {
		this.userFName = userFName;
	}

	public String getYearOfManufacture1() {
		return yearOfManufacture1;
	}

	public void setYearOfManufacture1(String yearOfManufacture1) {
		this.yearOfManufacture1 = yearOfManufacture1;
	}

	public String getCarRegisteredCity1() {
		return carRegisteredCity1;
	}

	public void setCarRegisteredCity1(String carRegisteredCity1) {
		this.carRegisteredCity1 = carRegisteredCity1;
	}

	public String getDop_dd1() {
		return dop_dd1;
	}

	public void setDop_dd1(String dop_dd1) {
		this.dop_dd1 = dop_dd1;
	}

	public String getDop_mm1() {
		return dop_mm1;
	}

	public void setDop_mm1(String dop_mm1) {
		this.dop_mm1 = dop_mm1;
	}

	public String getDop_yy1() {
		return dop_yy1;
	}

	public void setDop_yy1(String dop_yy1) {
		this.dop_yy1 = dop_yy1;
	}

	public String getVehicleManufacturerName1() {
		return vehicleManufacturerName1;
	}

	public void setVehicleManufacturerName1(String vehicleManufacturerName1) {
		this.vehicleManufacturerName1 = vehicleManufacturerName1;
	}

	public String getVehicleModelCode1() {
		return vehicleModelCode1;
	}

	public void setVehicleModelCode1(String vehicleModelCode1) {
		this.vehicleModelCode1 = vehicleModelCode1;
	}

	public String getUserfName1() {
		return userfName1;
	}

	public void setUserfName1(String userfName1) {
		this.userfName1 = userfName1;
	}
}
