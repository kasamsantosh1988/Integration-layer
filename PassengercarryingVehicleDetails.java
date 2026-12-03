package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

import com.fasterxml.jackson.annotation.JsonProperty;


public class PassengercarryingVehicleDetails {
	
	@ApiModelProperty(required = true, example ="Comprehensive", allowableValues="Comprehensive,ThirdParty")
	private String typeofCover;
	
	@ApiModelProperty(required = false, example = "Commercial", value = "If VGC Usage Type is Required, If VPCV Usage Type is not Required", allowableValues = "Commercial, Private")
	private String usageType;
	
	@ApiModelProperty(value = "Previous Policy Addon Cover details", example = "DepreciationWaiverClause, WindShieldGlassclause, EMIProtectorCover, LossofIncomeCover")
	private String addOnsOptedInPreviousPolicy;
	
	@ApiModelProperty(value = "Manufacture Year of the vehicle (should be changed if VGC with '2015')", required = true, example = "2015", position=1)
	private String yearOfManufacture;
	
	@ApiModelProperty(required=true, example="30/09/2016")
	private String vehicleRegistrationDate;
	
	@ApiModelProperty(value = "Previous Policy Expiry Date ", required = true, example = "19/07/2017")
	private String previousPolicyExpiryDate;
	
	@ApiModelProperty(value = "Manufacturer's Name (should be changed if VGC with 'TATA MOTORS LTD.')", allowableValues = "HONDA MOTORS LTD, TATA MOTORS LTD, FORD, HINDUSTHAN MOTOR LTD, SKODA, BMW, VOLKSWAGEN, GENERAL MOTORS, NISSAN, MARUTI UDYOG LIMITED, ROLLS ROYCE, SONALIKA INTERNATIONAL, FIAT, TOYOTA KIRLOSKAR MOTOR LTD, HYUNDAI MOTORS LTD, MERCEDES-BENZ, MITSUBISHI, MAHINDRA", required = true, example = "TATA MOTORS LTD.")
	private String vehicleManufacturerName;
	
	@ApiModelProperty(value = "Vehicle Model Code (should be changed if VGC with 'GC0189')", required = true, example = "PV0208")
	private String vehicleModelCode;

	@ApiModelProperty(example = "1", allowableValues = "0, 1, 2, 3, 4")
	private String noOfDrivers;
	
	@ApiModelProperty(required = true, example ="397100")
	private String originalIdv;
	
	@ApiModelProperty(required = true, example ="0")
	private String modifyYourIdv;
	
	@ApiModelProperty(required = true, example ="397100", value = "Formula is (originalIdv + ((modifyYourIdv/100) * originalIdv)). , Not required for Type of Cover is Third Party.")
	private String modifiedIdvValue;
	
	@ApiModelProperty(hidden = true)
	private String drivingExperience;
	
	@ApiModelProperty(hidden = true , example="1000")
	private String averageMonthlyMileageRun;
	
	@ApiModelProperty(value = "Parking During Day...(Possible values are Covered Park,Open Park,Road Side Parking,Parking Lot)", required = true, example = "Open Park")
	private String parkingDuringDay;
	
	@ApiModelProperty(value = "Parking During Night...(Possible values are Covered Park,Open Park,Road Side Parking,Parking Lot)", required = true, example = "Covered Park")
	private String parkingDuringNight;
	
	@ApiModelProperty(value = "Vehicle Registered in the Name", allowableValues = "Individual, Company", required = true, example = "Individual")
	private String vehicleRegisteredInTheNameOf;
	
	@ApiModelProperty(value = "If Company is given in Vehicle Registered Name", required = false, example = "")
	//@Size(min = 1, max = 150)
	private String companyNameForCar;
	
	@ApiModelProperty(value = "is-BiFuelKit available", allowableValues = "Yes, No", required = true, example = "No")
	private String isBiFuelKit;
	
	@ApiModelProperty(required = true, example ="ADD ON")
	private String typeOfBiFuelKit;
	
	@ApiModelProperty(value = "Type of kit is-BiFuelKit-Yes available for addon Value given", required = false, example = "1000")
	private String addonValue;
	
	@ApiModelProperty(value = "Vehicle Mostly Driven ON", allowableValues = "City roads, Inside Airport, Highways, Hilly areas, Village roads, Others", required = true, example = "Highways")
	private String vehicleMostlyDrivenOn;
	
	@ApiModelProperty(required = true, example ="No")
	private String isVehicleUsedFordrivingTuition;
	
	@ApiModelProperty(required = true, example = "Third Party", value = "Previous Policy Type", allowableValues = "Comprehensive, Third Party")
	private String previousPolicyType; 
	
	@ApiModelProperty(required = true, example ="asdasd2wrasdf")
	private String previousPolicyNo; 
	
	@ApiModelProperty(required = true, example = "ICICI LOMBARD GENERAL INSURANCE COMPANY LTD", value = "Name of Previous Insurer", allowableValues = "FUTURE GENERALI INSURANCE COMPANY LIMITED, BHARTI AXA GENERAL INSURANCE COMPANY LIMITED, CHOLAMANDALAM MS GENERAL INSURANCE COMPANY LTD, IFFCO TOKYO GENERAL INSURANCE COMPANY LTD, HDFC ERGO GENERAL INSURANCE COMPANY LTD, ICICI LOMBARD GENERAL INSURANCE COMPANY LTD, LnT GENERAL INSURANCE COMPANY LTD, MAGMA HDI GENERAL INSURANCE COMPANY LIMITED, NATIONAL INSURANCE COMPANY LIMITED, LIBERTY VIDEOCON GENERAL INSURANCE COMPANY LIMITED, ORIENTAL INSURANCE COMPANY LTD, RAHEJA QBE GENERAL INSURANCE COMPANY LIMITED, RELIANCE GENERAL INSURANCE COMPANY LTD, SBI GENERAL INSURANCE COMPANY LTD, TATA AIG GENERAL INSURANCE COMPANY LTD, THE NEW INDIA ASSURANCE COMPANY LTD, UNITED INDIA INSURANCE COMPANY LTD, UNIVERSAL SOMPO GENERAL INSURANCE CO. LTD, SHRIRAM GENERAL INSURANCE, BAJAJ ALLIANZ GENERAL INSURANCE LTD, ROYAL SUNDARAM GENERAL INSURANCE CO. LIMITED")
	private String previousInsurerName;
	
	@ApiModelProperty(required = true, example ="asdasd")
	private String previousinsurerAddress;
	
	@ApiModelProperty(required = true, example = "No", value = "Claim Made in Previous policy Insured", allowableValues = "Yes, No")
	private String claimsMadeInPreviousPolicy;
	
	@ApiModelProperty(value = "A value of current year NCB. If ncbprevious is 0 then current year is 20(0-20), 20-25, 25-35, 35-45, 45-50, 50-50", required = true, example = "")
	private String ncbcurrent;
	
	@ApiModelProperty(value = "If claimsMadeInPreviousPolicy is Yes then value is required.", required = true, example = "", allowableValues = "1, 2, 3, 4, 5")
	private String claimsReported;
	
	@ApiModelProperty(value = "If claimsMadeInPreviousPolicy is Yes then value is required", required = false, example = "50000")
	private String claimAmountReceived;
	
	@ApiModelProperty(required = true, example = "40", allowableValues = "0, 20, 25, 35, 45, 50")
	private String ncbprevious;
	
	@ApiModelProperty(required = true, example = "true", value = "Is Previous Policy Holder or not", allowableValues = "true, false")
	private String isPreviousPolicyHolder;
	
	@ApiModelProperty(value = "A Registeration Number of the vehicle", required = true, example = "TN 01 AB 1234")
	private String registrationNumber;
	
	@ApiModelProperty(value = "A Engine Number of the vehicle", required = true, example = "3312312312")
	private String engineNumber;
	
	@ApiModelProperty(value = "A Chassis Number of the vehicle", required = true, example = "31823114312")
	private String chassisNumber;
	
	private String isFinanced;
	
	private String financedValue;
	
	@ApiModelProperty(value = "Is the Vehicle Financed as Yes, then value is required.", required = true, example = "Reliance")
	private String financierName;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String cover_dri_othr_car_ass;
	
	@ApiModelProperty(value = "Possible values are 0, 50000 and 100000", required = true, example = "50000")
	private String accidentcoverforpaiddriver;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String legalliabilitytopaiddriver;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String fibreglass;
	
	private String tpriskOwndriver;
	
	private String tpriskOtherPaidDriver;
	
	private String tpriskOtherPaidDriver1;
	
	private String tpriskOtherPaidDriver2;
	
	private String tpriskOtherPaidDriver3;
	
	private String tpriskStatutoryTPPD;
	@ApiModelProperty(value = "Enter no of tpriskLluwDrivers", required = true, example = "1")
	private String tpriskLluwDrivers;
	
	@ApiModelProperty(value = "Enter no of tpriskLluwDrivers", required = true, example = "1")
	private String tpriskLluwEmployees;
	
	private String tpriskAdditionalTPPD;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = false, example = "Yes", allowableValues = "Yes, No")
	private String cover_non_elec_acc;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = false, example = "Yes", allowableValues = "Yes, No")
	private String cover_elec_acc;
	
	@ApiModelProperty(value = "A Array of nonElectricalAccessories", required = true, example = "")
	private NonElectricalAccessories nonElectricalAccesories;
	
	@ApiModelProperty(value = "A Array of ElectricalAccessories", required = true, example = "")
	private ElectricalAccessories electricalAccessories;
	
	private String dop_proposer;
	
	private String isNewOrSecondHand;
	
	private String isGoodCondition;
	
	private String conditionDetails;
	
	private String isPSDPP_Purpose;
	
	private String isCarriageOfGoods;
	
	@ApiModelProperty(value = "Enter owner dob", required = true, example = "15/08/1977")
	private String ownerDOB;
	
	@ApiModelProperty(value = "Enter driver dob", required = true, example = "18/09/1977")
	private String driverDOB;
	
	private String driverPhysicalInfirmity;
	
	private String driverPhysicalInfirmityName;
	
	private String isDriverAnyAccident;
	
	private String driverName;
	
	private String driverDOA;
	
	@ApiModelProperty(value = "Enter driver dob", required = true, example = "1000")
	private String driverLossCost;
	
	private String driverAccidentLoss;
	
	private String towingChargesCover;
	
	private String towingChargesCover_SI;
	
	@ApiModelProperty(value = "RegistrationAddressSameAsContactAddress", required = false, example = "")
	private String isRegistrationAddressSameAsContactAddress;
	
	@ApiModelProperty(value = "Proposer Registration Address One", required = true, example = "RegAddressOne")
	private String vehicleRegistrationAddress1;
	
	@ApiModelProperty(value = "Proposer Registration Address Two", required = true, example = "RegAddressTwo")
	private String vehicleRegistrationAddress2;
	
	@ApiModelProperty(value = "Proposer Registration Address Three", required = false, example = "RegAddressThree")
	private String vehicleRegistrationAddress3;
	
	@ApiModelProperty(value = "Proposer Registration Address Four", required = false, example = "RegAddressFour")
	private String vehicleRegistrationAddress4;
	
	@ApiModelProperty(value = "Proposer Registration City", required = true, example = "SALEM")
	private String vehicleRegistrationCity;
	
	@ApiModelProperty(value = "Proposer Registration PINCODE", required = true, example = "636008")
	private String vehicleRegistrationPinCode;
	
	@ApiModelProperty(value = "Proposer Registration STATE", required = true, example = "Tamilnadu")
	private String vehicleRegistrationState;

@ApiModelProperty(value = "If ncbprevious is 0 then 1, 2-20, 3-25, 4-35, 5-45, 6-50 - Required in ROLLOVER-GetQuote,CalculatePremium", required = true, example = "2")
	private String noClaimBonusPercent;
	
	@ApiModelProperty(value="cpaCoverisRequired",example="YES")
	private String cpaCoverisRequired;
	
	@ApiModelProperty(value = "only for CPACoverDetails details")
	private CPACoverDetails cpaCoverDetails;
	
	@ApiModelProperty(value = "Technical Discount")
	private Double technicalDiscount;
	
		@ApiModelProperty(value = "Default value is Yes if No flow should block in the update vehicle call.", required = true, example = "false")
	private String ValidPUCAvailable;
	
	@ApiModelProperty(value = "An optional field needs to be added in the update vehicle call.", required = false, example = "false")
	private String PUCnumber;
	
	@ApiModelProperty(value = "We need to validate with the inception date of the policy and it should be greater than inception date.", required = false, example = "false")
	private String PUCValidUpto;
	
	@ApiModelProperty(value = "RTO Name")
	private String rtoName;
	@ApiModelProperty(value = "Possible values are Yes or No", example = "No")
	private String isBreakinInsurance;
	
	@ApiModelProperty(value = "Possible values are Yes or No", example = "No")
	private String isVehicleInspected;
	
	@ApiModelProperty(value = "Possible values are combination of alphanumeric", example = "VIR345rftg")
	private String virNumber;
	
	@ApiModelProperty(value = "Possible values are date along timestamp", example = "22/04/2020 04:00:00")
	private String vehicleInspectionDate;
	
	@ApiModelProperty(value = "Bunk Code")
	private String bunkCode;
	
	//DCM-575
	@ApiModelProperty(value = "An optional field needs to be added in the update vehicle call.", required = false, example = "400916d19c13d8c60b17ec5811116f8a")
	private String fastTagId;
	
	@ApiModelProperty(value = "Possible values are Yes or No", required = true, example = "Yes")
	private String isCarOwnershipChanged; 
	
	//UserStory9838
	@ApiModelProperty(value = "Possible values are MIN,MAX,AVG", required = false, example = "MIN")
	private String idvExpe;
	
	//UserStory9862
	@ApiModelProperty(value = "Possible values are YES or NO", required = false, example = "Yes")
	private String theftConversionRisk;
		
	@ApiModelProperty(value = "Possible values are YES or NO", required = false, example = "Yes")
	private String indemnitytoHirer;

	
	@ApiModelProperty(value = "Possible values are YES or NO", required = false, example = "Yes")
	private String tyreMudguard;
	
	
	@ApiModelProperty(value = "The Possible Values are Yes/No.",example = "Yes")
	private String isValidDrivingLicenseAvailable;
	
	
	//UserStory12784
    @ApiModelProperty(value = "OEM IDV value", required = false, example = "38433")
	private Double oemIdv;
	
    @ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
   	private String geoExtension;
    
    // Loss Of Income
  	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
  	private String lossOfIncomeCover;
  	
  	@ApiModelProperty(value = "Possible values are multiples of 1000", example = "3000")
	private String lossOfIncomeCoverLimit;
	
	@ApiModelProperty(value = "Possible values are 1,2,3", example = "3")
	private String lossOfIncomeCoverDuration;
	
	@ApiModelProperty(value = "Possible values are Yes/No", example = "No")
	private String lossOfIncomeTheftLossClaim;

  	//Nil Depreciation 
  	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
  	private String depreciationWaiver;

  	//Wind Shield 
  	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
  	private String windShieldGlass;
  	
  	//EMI Protector
  	@ApiModelProperty(value = "Possible values are off/on", example = "off")
	private String emiProtectorClauseCover;
	
	@ApiModelProperty(value = "Possible values are only numeric", example = "100")
	private String emiProtectorClauseAmount;
	
	@ApiModelProperty(value = "Possible values are Yes/No", example = "No")
	private String emiProtectorTheftLossClaim;
	
	@ApiModelProperty(value = "Compulsory Deductible", required = false, example = "3000")
   	private Double compulsoryDeductible;
    
    @ApiModelProperty(value = "The Possible Values are Yes / No.", required = false, example = "Yes")
   	private String fittedWithAntiTheftDevice;
    
    @ApiModelProperty(value = "NCB Transfer Certificate Details", required = false)
    private NcbTransferData ncbTransferData;

    @ApiModelProperty(value = "Possible values are 1,2,3", example = "3")
    private String nfppToEmployees;

    @ApiModelProperty(value = "Possible values are 1,2,3", example = "3")
    private String nfppToNonEmployees;

    @ApiModelProperty(value = "The Possible Values are Yes / No.", required = false, example = "Yes")
    private String usageOfCommercialandPrivatePurpose;

    public String getRtoName() {
		return rtoName;
	}
	public void setRtoName(String rtoName) {
		this.rtoName = rtoName;
	}
	
	public String getTypeofCover() {
		return typeofCover;
	}
	public void setTypeofCover(String typeofCover) {
		this.typeofCover = typeofCover;
	}
	public String getUsageType() {
		return usageType;
	}
	public void setUsageType(String usageType) {
		this.usageType = usageType;
	}
	public String getYearOfManufacture() {
		return yearOfManufacture;
	}
	public void setYearOfManufacture(String yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}
	public String getVehicleRegistrationDate() {
		return vehicleRegistrationDate;
	}
	public void setVehicleRegistrationDate(String vehicleRegistrationDate) {
		this.vehicleRegistrationDate = vehicleRegistrationDate;
	}
	public String getPreviousPolicyExpiryDate() {
		return previousPolicyExpiryDate;
	}
	public void setPreviousPolicyExpiryDate(String previousPolicyExpiryDate) {
		this.previousPolicyExpiryDate = previousPolicyExpiryDate;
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
	public String getOriginalIdv() {
		return originalIdv;
	}
	public void setOriginalIdv(String originalIdv) {
		this.originalIdv = originalIdv;
	}
	public String getModifyYourIdv() {
		return modifyYourIdv;
	}
	public void setModifyYourIdv(String modifyYourIdv) {
		this.modifyYourIdv = modifyYourIdv;
	}
	public String getModifiedIdvValue() {
		return modifiedIdvValue;
	}
	public void setModifiedIdvValue(String modifiedIdvValue) {
		this.modifiedIdvValue = modifiedIdvValue;
	}
	public String getDrivingExperience() {
		return drivingExperience;
	}
	public void setDrivingExperience(String drivingExperience) {
		this.drivingExperience = drivingExperience;
	}
	public String getAverageMonthlyMileageRun() {
		return averageMonthlyMileageRun;
	}
	public void setAverageMonthlyMileageRun(String averageMonthlyMileageRun) {
		this.averageMonthlyMileageRun = averageMonthlyMileageRun;
	}
	public String getParkingDuringDay() {
		return parkingDuringDay;
	}
	public void setParkingDuringDay(String parkingDuringDay) {
		this.parkingDuringDay = parkingDuringDay;
	}
	public String getParkingDuringNight() {
		return parkingDuringNight;
	}
	public void setParkingDuringNight(String parkingDuringNight) {
		this.parkingDuringNight = parkingDuringNight;
	}
	public String getVehicleRegisteredInTheNameOf() {
		return vehicleRegisteredInTheNameOf;
	}
	public void setVehicleRegisteredInTheNameOf(String vehicleRegisteredInTheNameOf) {
		this.vehicleRegisteredInTheNameOf = vehicleRegisteredInTheNameOf;
	}
	public String getCompanyNameForCar() {
		return companyNameForCar;
	}
	public void setCompanyNameForCar(String companyNameForCar) {
		this.companyNameForCar = companyNameForCar;
	}
	public String getIsBiFuelKit() {
		return isBiFuelKit;
	}
	public void setIsBiFuelKit(String isBiFuelKit) {
		this.isBiFuelKit = isBiFuelKit;
	}
	public String getTypeOfBiFuelKit() {
		return typeOfBiFuelKit;
	}
	public void setTypeOfBiFuelKit(String typeOfBiFuelKit) {
		this.typeOfBiFuelKit = typeOfBiFuelKit;
	}
	public String getAddonValue() {
		return addonValue;
	}
	public void setAddonValue(String addonValue) {
		this.addonValue = addonValue;
	}
	public String getVehicleMostlyDrivenOn() {
		return vehicleMostlyDrivenOn;
	}
	public void setVehicleMostlyDrivenOn(String vehicleMostlyDrivenOn) {
		this.vehicleMostlyDrivenOn = vehicleMostlyDrivenOn;
	}
	public String getIsVehicleUsedFordrivingTuition() {
		return isVehicleUsedFordrivingTuition;
	}
	public void setIsVehicleUsedFordrivingTuition(String isVehicleUsedFordrivingTuition) {
		this.isVehicleUsedFordrivingTuition = isVehicleUsedFordrivingTuition;
	}
	public String getPreviousPolicyType() {
		return previousPolicyType;
	}
	public void setPreviousPolicyType(String previousPolicyType) {
		this.previousPolicyType = previousPolicyType;
	}
	public String getPreviousPolicyNo() {
		return previousPolicyNo;
	}
	public void setPreviousPolicyNo(String previousPolicyNo) {
		this.previousPolicyNo = previousPolicyNo;
	}
	public String getPreviousInsurerName() {
		return previousInsurerName;
	}
	public void setPreviousInsurerName(String previousInsurerName) {
		this.previousInsurerName = previousInsurerName;
	}
	public String getPreviousinsurerAddress() {
		return previousinsurerAddress;
	}
	public void setPreviousinsurerAddress(String previousinsurerAddress) {
		this.previousinsurerAddress = previousinsurerAddress;
	}
	public String getClaimsMadeInPreviousPolicy() {
		return claimsMadeInPreviousPolicy;
	}
	public void setClaimsMadeInPreviousPolicy(String claimsMadeInPreviousPolicy) {
		this.claimsMadeInPreviousPolicy = claimsMadeInPreviousPolicy;
	}
	public String getNcbcurrent() {
		return ncbcurrent;
	}
	public void setNcbcurrent(String ncbcurrent) {
		this.ncbcurrent = ncbcurrent;
	}
	public String getClaimsReported() {
		return claimsReported;
	}
	public void setClaimsReported(String claimsReported) {
		this.claimsReported = claimsReported;
	}
	public String getClaimAmountReceived() {
		return claimAmountReceived;
	}
	public void setClaimAmountReceived(String claimAmountReceived) {
		this.claimAmountReceived = claimAmountReceived;
	}
	public String getNcbprevious() {
		return ncbprevious;
	}
	public void setNcbprevious(String ncbprevious) {
		this.ncbprevious = ncbprevious;
	}
	public String getIsPreviousPolicyHolder() {
		return isPreviousPolicyHolder;
	}
	public void setIsPreviousPolicyHolder(String isPreviousPolicyHolder) {
		this.isPreviousPolicyHolder = isPreviousPolicyHolder;
	}
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public String getEngineNumber() {
		return engineNumber;
	}
	public void setEngineNumber(String engineNumber) {
		this.engineNumber = engineNumber;
	}
	public String getChassisNumber() {
		return chassisNumber;
	}
	public void setChassisNumber(String chassisNumber) {
		this.chassisNumber = chassisNumber;
	}
	public String getIsFinanced() {
		return isFinanced;
	}
	public void setIsFinanced(String isFinanced) {
		this.isFinanced = isFinanced;
	}
	public String getFinancedValue() {
		return financedValue;
	}
	public void setFinancedValue(String financedValue) {
		this.financedValue = financedValue;
	}
	public String getFinancierName() {
		return financierName;
	}
	public void setFinancierName(String financierName) {
		this.financierName = financierName;
	}
	public String getIsRegistrationAddressSameAsContactAddress() {
		return isRegistrationAddressSameAsContactAddress;
	}
	public void setIsRegistrationAddressSameAsContactAddress(String isRegistrationAddressSameAsContactAddress) {
		this.isRegistrationAddressSameAsContactAddress = isRegistrationAddressSameAsContactAddress;
	}
	public String getVehicleRegistrationAddress1() {
		return vehicleRegistrationAddress1;
	}
	public void setVehicleRegistrationAddress1(String vehicleRegistrationAddress1) {
		this.vehicleRegistrationAddress1 = vehicleRegistrationAddress1;
	}
	public String getVehicleRegistrationAddress2() {
		return vehicleRegistrationAddress2;
	}
	public void setVehicleRegistrationAddress2(String vehicleRegistrationAddress2) {
		this.vehicleRegistrationAddress2 = vehicleRegistrationAddress2;
	}
	public String getVehicleRegistrationAddress3() {
		return vehicleRegistrationAddress3;
	}
	public void setVehicleRegistrationAddress3(String vehicleRegistrationAddress3) {
		this.vehicleRegistrationAddress3 = vehicleRegistrationAddress3;
	}
	public String getVehicleRegistrationAddress4() {
		return vehicleRegistrationAddress4;
	}
	public void setVehicleRegistrationAddress4(String vehicleRegistrationAddress4) {
		this.vehicleRegistrationAddress4 = vehicleRegistrationAddress4;
	}
	public String getVehicleRegistrationCity() {
		return vehicleRegistrationCity;
	}
	public void setVehicleRegistrationCity(String vehicleRegistrationCity) {
		this.vehicleRegistrationCity = vehicleRegistrationCity;
	}
	public String getVehicleRegistrationPinCode() {
		return vehicleRegistrationPinCode;
	}
	public void setVehicleRegistrationPinCode(String vehicleRegistrationPinCode) {
		this.vehicleRegistrationPinCode = vehicleRegistrationPinCode;
	}
	public String getVehicleRegistrationState() {
		return vehicleRegistrationState;
	}
	public void setVehicleRegistrationState(String vehicleRegistrationState) {
		this.vehicleRegistrationState = vehicleRegistrationState;
	}
	public String getCover_dri_othr_car_ass() {
		return cover_dri_othr_car_ass;
	}
	public void setCover_dri_othr_car_ass(String cover_dri_othr_car_ass) {
		this.cover_dri_othr_car_ass = cover_dri_othr_car_ass;
	}
	public String getAccidentcoverforpaiddriver() {
		return accidentcoverforpaiddriver;
	}
	public void setAccidentcoverforpaiddriver(String accidentcoverforpaiddriver) {
		this.accidentcoverforpaiddriver = accidentcoverforpaiddriver;
	}
	public String getLegalliabilitytopaiddriver() {
		return legalliabilitytopaiddriver;
	}
	public void setLegalliabilitytopaiddriver(String legalliabilitytopaiddriver) {
		this.legalliabilitytopaiddriver = legalliabilitytopaiddriver;
	}
	public String getFibreglass() {
		return fibreglass;
	}
	public void setFibreglass(String fibreglass) {
		this.fibreglass = fibreglass;
	}
	public String getTpriskOwndriver() {
		return tpriskOwndriver;
	}
	public void setTpriskOwndriver(String tpriskOwndriver) {
		this.tpriskOwndriver = tpriskOwndriver;
	}
	public String getTpriskOtherPaidDriver() {
		return tpriskOtherPaidDriver;
	}
	public void setTpriskOtherPaidDriver(String tpriskOtherPaidDriver) {
		this.tpriskOtherPaidDriver = tpriskOtherPaidDriver;
	}
	public String getTpriskOtherPaidDriver1() {
		return tpriskOtherPaidDriver1;
	}
	public void setTpriskOtherPaidDriver1(String tpriskOtherPaidDriver1) {
		this.tpriskOtherPaidDriver1 = tpriskOtherPaidDriver1;
	}
	public String getTpriskOtherPaidDriver2() {
		return tpriskOtherPaidDriver2;
	}
	public void setTpriskOtherPaidDriver2(String tpriskOtherPaidDriver2) {
		this.tpriskOtherPaidDriver2 = tpriskOtherPaidDriver2;
	}
	public String getTpriskOtherPaidDriver3() {
		return tpriskOtherPaidDriver3;
	}
	public void setTpriskOtherPaidDriver3(String tpriskOtherPaidDriver3) {
		this.tpriskOtherPaidDriver3 = tpriskOtherPaidDriver3;
	}
	public String getTpriskStatutoryTPPD() {
		return tpriskStatutoryTPPD;
	}
	public void setTpriskStatutoryTPPD(String tpriskStatutoryTPPD) {
		this.tpriskStatutoryTPPD = tpriskStatutoryTPPD;
	}
	public String getTpriskLluwDrivers() {
		return tpriskLluwDrivers;
	}
	public void setTpriskLluwDrivers(String tpriskLluwDrivers) {
		this.tpriskLluwDrivers = tpriskLluwDrivers;
	}
	public String getTpriskLluwEmployees() {
		return tpriskLluwEmployees;
	}
	public void setTpriskLluwEmployees(String tpriskLluwEmployees) {
		this.tpriskLluwEmployees = tpriskLluwEmployees;
	}
	public String getTpriskAdditionalTPPD() {
		return tpriskAdditionalTPPD;
	}
	public void setTpriskAdditionalTPPD(String tpriskAdditionalTPPD) {
		this.tpriskAdditionalTPPD = tpriskAdditionalTPPD;
	}
	public String getCover_non_elec_acc() {
		return cover_non_elec_acc;
	}
	public void setCover_non_elec_acc(String cover_non_elec_acc) {
		this.cover_non_elec_acc = cover_non_elec_acc;
	}
	public String getCover_elec_acc() {
		return cover_elec_acc;
	}
	public void setCover_elec_acc(String cover_elec_acc) {
		this.cover_elec_acc = cover_elec_acc;
	}
	public NonElectricalAccessories getNonElectricalAccesories() {
		return nonElectricalAccesories;
	}
	public void setNonElectricalAccesories(NonElectricalAccessories nonElectricalAccesories) {
		this.nonElectricalAccesories = nonElectricalAccesories;
	}
	public ElectricalAccessories getElectricalAccessories() {
		return electricalAccessories;
	}
	public void setElectricalAccessories(ElectricalAccessories electricalAccessories) {
		this.electricalAccessories = electricalAccessories;
	}
	public String getDop_proposer() {
		return dop_proposer;
	}
	public void setDop_proposer(String dop_proposer) {
		this.dop_proposer = dop_proposer;
	}
	public String getIsNewOrSecondHand() {
		return isNewOrSecondHand;
	}
	public void setIsNewOrSecondHand(String isNewOrSecondHand) {
		this.isNewOrSecondHand = isNewOrSecondHand;
	}
	public String getIsGoodCondition() {
		return isGoodCondition;
	}
	public void setIsGoodCondition(String isGoodCondition) {
		this.isGoodCondition = isGoodCondition;
	}
	public String getConditionDetails() {
		return conditionDetails;
	}
	public void setConditionDetails(String conditionDetails) {
		this.conditionDetails = conditionDetails;
	}
	public String getIsPSDPP_Purpose() {
		return isPSDPP_Purpose;
	}
	public void setIsPSDPP_Purpose(String isPSDPP_Purpose) {
		this.isPSDPP_Purpose = isPSDPP_Purpose;
	}
	public String getIsCarriageOfGoods() {
		return isCarriageOfGoods;
	}
	public void setIsCarriageOfGoods(String isCarriageOfGoods) {
		this.isCarriageOfGoods = isCarriageOfGoods;
	}
	public String getOwnerDOB() {
		return ownerDOB;
	}
	public void setOwnerDOB(String ownerDOB) {
		this.ownerDOB = ownerDOB;
	}
	public String getDriverDOB() {
		return driverDOB;
	}
	public void setDriverDOB(String driverDOB) {
		this.driverDOB = driverDOB;
	}
	public String getDriverPhysicalInfirmity() {
		return driverPhysicalInfirmity;
	}
	public void setDriverPhysicalInfirmity(String driverPhysicalInfirmity) {
		this.driverPhysicalInfirmity = driverPhysicalInfirmity;
	}
	public String getDriverPhysicalInfirmityName() {
		return driverPhysicalInfirmityName;
	}
	public void setDriverPhysicalInfirmityName(String driverPhysicalInfirmityName) {
		this.driverPhysicalInfirmityName = driverPhysicalInfirmityName;
	}
	public String getIsDriverAnyAccident() {
		return isDriverAnyAccident;
	}
	public void setIsDriverAnyAccident(String isDriverAnyAccident) {
		this.isDriverAnyAccident = isDriverAnyAccident;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getDriverDOA() {
		return driverDOA;
	}
	public void setDriverDOA(String driverDOA) {
		this.driverDOA = driverDOA;
	}
	public String getDriverLossCost() {
		return driverLossCost;
	}
	public void setDriverLossCost(String driverLossCost) {
		this.driverLossCost = driverLossCost;
	}
	public String getDriverAccidentLoss() {
		return driverAccidentLoss;
	}
	public void setDriverAccidentLoss(String driverAccidentLoss) {
		this.driverAccidentLoss = driverAccidentLoss;
	}
	public String getTowingChargesCover() {
		return towingChargesCover;
	}
	public void setTowingChargesCover(String towingChargesCover) {
		this.towingChargesCover = towingChargesCover;
	}
	public String getTowingChargesCover_SI() {
		return towingChargesCover_SI;
	}
	public void setTowingChargesCover_SI(String towingChargesCover_SI) {
		this.towingChargesCover_SI = towingChargesCover_SI;
	}
	public String getNoOfDrivers() {
		return noOfDrivers;
	}
	public void setNoOfDrivers(String noOfDrivers) {
		this.noOfDrivers = noOfDrivers;	
	}
public String getNoClaimBonusPercent() {
		return noClaimBonusPercent;
	}
	public void setNoClaimBonusPercent(String noClaimBonusPercent) {
		this.noClaimBonusPercent = noClaimBonusPercent;
	}	
	@JsonProperty("cpaCoverisRequired")
	public String getCpaCoverIsRequired() {
		return cpaCoverisRequired;
	}
	@JsonProperty("cpaCoverisRequired")
	public void setCpaCoverisRequired(String cpaCoverIsRequired) {
		this.cpaCoverisRequired = cpaCoverIsRequired;
	}
	public CPACoverDetails getCpaCoverDetails() {
		return cpaCoverDetails;
	}
	public void setCpaCoverDetails(CPACoverDetails cpaCoverDetails) {
		this.cpaCoverDetails = cpaCoverDetails;
	}
	public Double getTechnicalDiscount() {
		return technicalDiscount;
	}
	public void setTechnicalDiscount(Double technicalDiscount) {
		this.technicalDiscount = technicalDiscount;
	}
	
		public String getValidPUCAvailable() {
		return ValidPUCAvailable;
	}
	
	public void setValidPUCAvailable(String validPUCAvailable) {
		ValidPUCAvailable = validPUCAvailable;
	}

	public String getPUCnumber() {
		return PUCnumber;
	}

	public void setPUCnumber(String pUCnumber) {
		PUCnumber = pUCnumber;
	}

	public String getPUCValidUpto() {
		return PUCValidUpto;
	}

	public void setPUCValidUpto(String pUCValidUpto) {
		PUCValidUpto = pUCValidUpto;
	}
       public String getIsBreakinInsurance() {
		return isBreakinInsurance;
	}
	public void setIsBreakinInsurance(String isBreakinInsurance) {
		this.isBreakinInsurance = isBreakinInsurance;
	}
	public String getIsVehicleInspected() {
		return isVehicleInspected;
	}
	public void setIsVehicleInspected(String isVehicleInspected) {
		this.isVehicleInspected = isVehicleInspected;
	}
	public String getVirNumber() {
		return virNumber;
	}
	public void setVirNumber(String virNumber) {
		this.virNumber = virNumber;
	}
	public String getVehicleInspectionDate() {
		return vehicleInspectionDate;
	}
	public void setVehicleInspectionDate(String vehicleInspectionDate) {
		this.vehicleInspectionDate = vehicleInspectionDate;
	}	
	/**
	 * @return the bunkCode
	 */
	public String getBunkCode() {
		return bunkCode;
	}
	/**
	 * @param bunkCode the bunkCode to set
	 */
	public void setBunkCode(String bunkCode) {
		this.bunkCode = bunkCode;
	}
	public String getFastTagId() {
		return fastTagId;
	}
	public void setFastTagId(String fastTagId) {
		this.fastTagId = fastTagId;
	}
	public String getIsCarOwnershipChanged() {
		return isCarOwnershipChanged;
	}
	public void setIsCarOwnershipChanged(String isCarOwnershipChanged) {
		this.isCarOwnershipChanged = isCarOwnershipChanged;
	}
	public String getIdvExpe() {
		return idvExpe;
	}
	public void setIdvExpe(String idvExpe) {
		this.idvExpe = idvExpe;
	}
	public String getTheftConversionRisk() {
		return theftConversionRisk;
	}
	public void setTheftConversionRisk(String theftConversionRisk) {
		this.theftConversionRisk = theftConversionRisk;
	}
	public String getIndemnitytoHirer() {
		return indemnitytoHirer;
	}
	public void setIndemnitytoHirer(String indemnitytoHirer) {
		this.indemnitytoHirer = indemnitytoHirer;
	}

	public String getTyreMudguard() {
		return tyreMudguard;
	}
	public void setTyreMudguard(String tyreMudguard) {
		this.tyreMudguard = tyreMudguard;
	}
	
	public String getIsValidDrivingLicenseAvailable() {
		return isValidDrivingLicenseAvailable;
	}
	public void setIsValidDrivingLicenseAvailable(String isValidDrivingLicenseAvailable) {
		this.isValidDrivingLicenseAvailable = isValidDrivingLicenseAvailable;
	}
	public Double getOemIdv() {
		return oemIdv;
	}
	public void setOemIdv(Double oemIdv) {
		this.oemIdv = oemIdv;
	}
	public String getGeoExtension() {
		return geoExtension;
	}
	public void setGeoExtension(String geoExtension) {
		this.geoExtension = geoExtension;
	}
	public String getDepreciationWaiver() {
		return depreciationWaiver;
	}
	public void setDepreciationWaiver(String depreciationWaiver) {
		this.depreciationWaiver = depreciationWaiver;
	}
	public String getWindShieldGlass() {
		return windShieldGlass;
	}
	public void setWindShieldGlass(String windShieldGlass) {
		this.windShieldGlass = windShieldGlass;
	}
	public String getLossOfIncomeCover() {
		return lossOfIncomeCover;
	}
	public void setLossOfIncomeCover(String lossOfIncomeCover) {
		this.lossOfIncomeCover = lossOfIncomeCover;
	}
	public String getLossOfIncomeCoverLimit() {
		return lossOfIncomeCoverLimit;
	}
	public void setLossOfIncomeCoverLimit(String lossOfIncomeCoverLimit) {
		this.lossOfIncomeCoverLimit = lossOfIncomeCoverLimit;
	}
	public String getLossOfIncomeCoverDuration() {
		return lossOfIncomeCoverDuration;
	}
	public void setLossOfIncomeCoverDuration(String lossOfIncomeCoverDuration) {
		this.lossOfIncomeCoverDuration = lossOfIncomeCoverDuration;
	}
	public String getEmiProtectorClauseCover() {
		return emiProtectorClauseCover;
	}
	public void setEmiProtectorClauseCover(String emiProtectorClauseCover) {
		this.emiProtectorClauseCover = emiProtectorClauseCover;
	}
	public String getEmiProtectorClauseAmount() {
		return emiProtectorClauseAmount;
	}
	public void setEmiProtectorClauseAmount(String emiProtectorClauseAmount) {
		this.emiProtectorClauseAmount = emiProtectorClauseAmount;
	}
	public String getAddOnsOptedInPreviousPolicy() {
		return addOnsOptedInPreviousPolicy;
	}
	public void setAddOnsOptedInPreviousPolicy(String addOnsOptedInPreviousPolicy) {
		this.addOnsOptedInPreviousPolicy = addOnsOptedInPreviousPolicy;
	}
	public String getLossOfIncomeTheftLossClaim() {
		return lossOfIncomeTheftLossClaim;
	}
	public void setLossOfIncomeTheftLossClaim(String lossOfIncomeTheftLossClaim) {
		this.lossOfIncomeTheftLossClaim = lossOfIncomeTheftLossClaim;
	}
	public String getEmiProtectorTheftLossClaim() {
		return emiProtectorTheftLossClaim;
	}
	public void setEmiProtectorTheftLossClaim(String emiProtectorTheftLossClaim) {
		this.emiProtectorTheftLossClaim = emiProtectorTheftLossClaim;
	}
	
	public Double getCompulsoryDeductible() {
		return compulsoryDeductible;
	}
	public void setCompulsoryDeductible(Double compulsoryDeductible) {
		this.compulsoryDeductible = compulsoryDeductible;
	}
	public String getFittedWithAntiTheftDevice() {
		return fittedWithAntiTheftDevice;
	}
	public void setFittedWithAntiTheftDevice(String fittedWithAntiTheftDevice) {
		this.fittedWithAntiTheftDevice = fittedWithAntiTheftDevice;
	}
	public NcbTransferData getNcbTransferData() {
		return ncbTransferData;
	}
	public void setNcbTransferData(NcbTransferData ncbTransferData) {
		this.ncbTransferData = ncbTransferData;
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
	public String getUsageOfCommercialandPrivatePurpose() {
		return usageOfCommercialandPrivatePurpose;
	}
	public void setUsageOfCommercialandPrivatePurpose(String usageOfCommercialandPrivatePurpose) {
		this.usageOfCommercialandPrivatePurpose = usageOfCommercialandPrivatePurpose;
	}
}
