package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MiscellaneousVehicleDetails {

	@ApiModelProperty(required = true, example = "ThirdParty", value = "Policy Type.")
	private String typeofCover;

	@ApiModelProperty(value = "Previous Policy Addon Cover details", example = "DepreciationWaiverClause, WindShieldGlassclause, EMIProtectorCover, LossofIncomeCover")
	private String addOnsOptedInPreviousPolicy;

	@ApiModelProperty(example = "1", allowableValues = "0, 1, 2, 3, 4")
	private String noOfPaiddriverOrCleaner;

	@ApiModelProperty(required = true, example = "Commercial", value = "Vehicle Usage Type", allowableValues = "Commercial, Private")
	private String usageType;

	@ApiModelProperty(required = true, example = "2015", value = "Vehicle Year Of Manufacture")
	private String yearOfManufacture;

	@ApiModelProperty(required = true, example = "18/09/2015", value = "Vehicle Registration Date")
	private String vehicleRegistrationDate;

	@ApiModelProperty(required = true, example = "17/09/2017", value = "Previous Policy ExpiryDate")
	private String previousPolicyExpiryDate;

	@ApiModelProperty(required = true, example = "TATA MOTORS LTD.", value = "Vehicle Manufacturer Name")
	private String vehicleManufacturerName;

	@ApiModelProperty(required = true, example = "GC0928", value = "Vehicle Model Code")
	private String vehicleModelCode;

	@ApiModelProperty(required = true, example = "0", value = "Modify Your Idv")
	private String modifyYourIdv;

	@ApiModelProperty(required = true, example = "0", value = "Modified Idv Value")
	private String modifiedIdvValue;

	@ApiModelProperty(example = "1", allowableValues = "0, 1, 2, 3, 4")
	private String noOfDrivers;

	@ApiModelProperty(required = true, example = "Open Park", value = "Parking During Day")
	private String parkingDuringDay;

	@ApiModelProperty(required = true, example = "Open Park", value = "parking During Night")
	private String parkingDuringNight;

	@ApiModelProperty(required = true, example = "Individual", value = "Vehicle Registered In The Name Of", allowableValues = "Individual, Company")
	private String vehicleRegisteredInTheNameOf;

	@ApiModelProperty(required = false, example = "", value = "Vehicle registered Company Name For Car")
	private String companyNameForCar;

	@ApiModelProperty(required = true, example = "No", value = "Is BiFuel Kit", allowableValues = "Yes, No")
	private String isBiFuelKit;

	@ApiModelProperty(required = false, example = "InBuilt", value = "Type Of BiFuel Kit", allowableValues = "InBuilt, AddOn")
	private String typeOfBiFuelKit;

	@ApiModelProperty(required = false, example = "", value = "Addon Value")
	private String addonValue;

	@ApiModelProperty(required = true, example = "Highways", value = "Vehicle Mostly Driven On", allowableValues = "City roads, Inside Airport, Highways, Hilly areas, Village roads, Others")
	private String vehicleMostlyDrivenOn;

	@ApiModelProperty(required = true, example = "No", value = "Is Vehicle Used For Driving Tuition", allowableValues = "Yes, No")
	private String isVehicleUsedFordrivingTuition;

	@ApiModelProperty(required = true, example = "Third Party", value = "Previous Policy Type", allowableValues = "Comprehensive, Third Party")
	private String previousPolicyType;

	@ApiModelProperty(required = true, example = "4564564564", value = "Previuos Policy Number")
	private String previousPolicyNo;

	@ApiModelProperty(required = true, example = "HDFC ERGO General Insurance Co. Ltd.", value = "Previous Insurer Name", allowableValues = "FUTURE GENERALI INSURANCE COMPANY LIMITED, BHARTI AXA GENERAL INSURANCE COMPANY LIMITED, CHOLAMANDALAM MS GENERAL INSURANCE COMPANY LTD, IFFCO TOKYO GENERAL INSURANCE COMPANY LTD, HDFC ERGO GENERAL INSURANCE COMPANY LTD, ICICI LOMBARD GENERAL INSURANCE COMPANY LTD, LnT GENERAL INSURANCE COMPANY LTD, MAGMA HDI GENERAL INSURANCE COMPANY LIMITED, NATIONAL INSURANCE COMPANY LIMITED, LIBERTY VIDEOCON GENERAL INSURANCE COMPANY LIMITED, ORIENTAL INSURANCE COMPANY LTD, RAHEJA QBE GENERAL INSURANCE COMPANY LIMITED, RELIANCE GENERAL INSURANCE COMPANY LTD, SBI GENERAL INSURANCE COMPANY LTD, TATA AIG GENERAL INSURANCE COMPANY LTD, THE NEW INDIA ASSURANCE COMPANY LTD, UNITED INDIA INSURANCE COMPANY LTD, UNIVERSAL SOMPO GENERAL INSURANCE CO. LTD, SHRIRAM GENERAL INSURANCE, BAJAJ ALLIANZ GENERAL INSURANCE LTD, ROYAL SUNDARAM GENERAL INSURANCE CO. LIMITED")
	private String previousInsurerName;

	@ApiModelProperty(required = true, example = "Door Number, Address, City, State", value = "Previous Insurer Address")
	private String previousinsurerAddress;

	@ApiModelProperty(required = true, example = "No", value = "Claims Made In Previous Policy", allowableValues = "Yes, No")
	private String claimsMadeInPreviousPolicy;

	@ApiModelProperty(required = true, example = "0", value = "NCB current")
	private String ncbcurrent;

	@ApiModelProperty(required = false, example = "", value = "Claims Reported in Previous Policy")
	private String claimsReported;

	@ApiModelProperty(required = false, example = "", value = "Claim Amount Received")
	private String claimAmountReceived;

	@ApiModelProperty(required = false, example = "", value = "NCB previous Policy")
	private String ncbprevious;

	@ApiModelProperty(required = true, example = "true", value = "Is Previous Policy Holder", allowableValues = "true, false")
	private String isPreviousPolicyHolder;

	@ApiModelProperty(required = true, example = "Tn41X2555", value = "Registration Number")
	private String registrationNumber;

	@ApiModelProperty(required = true, example = "4654564564564655", value = "Engine Number")
	private String engineNumber;

	@ApiModelProperty(required = true, example = "56456465465", value = "Chassis Number")
	private String chassisNumber;

	@ApiModelProperty(required = true, example = "No", value = "Is Car Financed", allowableValues = "Yes, No")
	private String isFinanced;

	@ApiModelProperty(required = false, example = "", value = "Financed Value")
	private String financedValue;

	@ApiModelProperty(required = false, example = "", value = "Financier Name")
	private String financierName;

	@ApiModelProperty(required = true, example = "Yes", value = "Cover for Driver othr car ass", allowableValues = "Yes, No")
	private String cover_dri_othr_car_ass;

	@ApiModelProperty(required = true, example = "200000", value = "Accident Cover for paid river")
	private String accidentcoverforpaiddriver;

	@ApiModelProperty(required = true, example = "No", value = "Legal Liability to paid Driver", allowableValues = "Yes, No")
	private String legalliabilitytopaiddriver;

	@ApiModelProperty(required = true, example = "Yes", value = "TP risk Owner Driver", allowableValues = "Yes, No")
	private String tpriskOwndriver;

	@ApiModelProperty(required = true, example = "Yes", value = "TP risk Other Paid Driver", allowableValues = "Yes, No")
	private String tpriskOtherPaidDriver;

	@ApiModelProperty(required = true, example = "sdbhbvhjb", value = "TP Risk Other Paid Driver 1")
	private String tpriskOtherPaidDriver1;

	@ApiModelProperty(required = true, example = "sdfbhgvbvd", value = "TP Risk Other Paid Driver 2")
	private String tpriskOtherPaidDriver2;

	@ApiModelProperty(required = true, example = "fvhdfhvhdfvh", value = "TP Risk Other Paid Driver 3")
	private String tpriskOtherPaidDriver3;

	@ApiModelProperty(required = true, example = "No", value = "TP Risk Statutory TPPD", allowableValues = "No, Yes")
	private String tpriskStatutoryTPPD;

	@ApiModelProperty(required = true, example = "1", value = "TP Risk Legal liability uw Drivers")
	private String tpriskLluwDrivers;

	@ApiModelProperty(required = true, example = "1", value = "TP Risk Legal liability uw Employees")
	private String tpriskLluwEmployees;

	@ApiModelProperty(required = true, example = "Yes", value = "TP Risk Additional TPPD", allowableValues = "Yes, No")
	private String tpriskAdditionalTPPD;

	@ApiModelProperty(required = true, example = "Yes", value = "Cover for Non Electric accessories", allowableValues = "Yes, No")
	private String cover_non_elec_acc;

	@ApiModelProperty(required = true, example = "Yes", value = "Cover for Electric accessories", allowableValues = "Yes, No")
	private String cover_elec_acc;

	@ApiModelProperty(required = true, example = "", value = "An array of Non Electric accessories that should be covered")
	private NonElectricalAccessories nonElectricalAccesories;

	@ApiModelProperty(required = true, example = "", value = "An array of Electric accessories that should be covered")
	private ElectricalAccessories electricalAccessories;

	@ApiModelProperty(required = true, example = "", value = "An array of Trailer Details if applicable")
	private Trailers trailers;

	@ApiModelProperty(required = true, example = "12/08/1990", value = "Date of Birth for Proposer")
	private String dop_proposer;

	@ApiModelProperty(required = true, example = "New", value = "Is New Or Second Hand", allowableValues = "New, Second Hand")
	private String isNewOrSecondHand;

	@ApiModelProperty(required = true, example = "Yes", value = "Is Good Condition", allowableValues = "Yes, No")
	private String isGoodCondition;

	@ApiModelProperty(required = false, example = "", value = "Condition Details")
	private String conditionDetails;

	@ApiModelProperty(required = true, example = "Yes", value = "Is PSDPP Purpose", allowableValues = "Yes, No")
	private String isPSDPP_Purpose;

	@ApiModelProperty(required = true, example = "Yes", value = "Is Carriage Of Goods", allowableValues = "Yes, No")
	private String isCarriageOfGoods;

	@ApiModelProperty(required = true, example = "18/04/1958", value = "Owner DOB")
	private String ownerDOB;

	@ApiModelProperty(required = true, example = "7/11/1991", value = "Driver DOB")
	private String driverDOB;

	@ApiModelProperty(required = true, example = "Yes", value = "Driver Physical Infirmity", allowableValues = "Yes, No")
	private String driverPhysicalInfirmity;

	@ApiModelProperty(required = true, example = "sdhcvsdvb", value = "Driver Physical Infirmity Name")
	private String driverPhysicalInfirmityName;

	@ApiModelProperty(required = true, example = "Yes", value = "Is Driver meat with Any Accident", allowableValues = "Yes, No")
	private String isDriverAnyAccident;

	@ApiModelProperty(required = true, example = "sfdvbsdvbcsdf", value = "Driver Name")
	private String driverName;

	@ApiModelProperty(required = true, example = "21/09/2011", value = "Driver Date Of Accident")
	private String driverDOA;

	@ApiModelProperty(required = true, example = "100000", value = "Driver Loss Cost")
	private String driverLossCost;

	@ApiModelProperty(required = true, example = "sdfbhsdbhsdbcvjhs", value = "Driver Accident Loss")
	private String driverAccidentLoss;

	@ApiModelProperty(required = true, example = "Yes", value = "Is Registration Address Same As Contact Address", allowableValues = "Yes, No")
	private String isRegistrationAddressSameAsContactAddress;

	@ApiModelProperty(required = true, example = "Address 1", value = "Vehicle Registration Address 1")
	private String vehicleRegistrationAddress1;

	@ApiModelProperty(required = true, example = "Address 2", value = "Vehicle Registration Address 2")
	private String vehicleRegistrationAddress2;

	@ApiModelProperty(required = true, example = "Address 3", value = "Vehicle Registration Address 3")
	private String vehicleRegistrationAddress3;

	@ApiModelProperty(required = true, example = "Address 4", value = "Vehicle Registration Address 4")
	private String vehicleRegistrationAddress4;

	@ApiModelProperty(required = true, example = "AKOLA", value = "Vehicle Registration City")
	private String vehicleRegistrationCity;

	@ApiModelProperty(required = true, example = "600081", value = "Vehicle Registration Pin Code")
	private String vehicleRegistrationPinCode;

	@ApiModelProperty(required = true, example = "Maharashtra", value = "Vehicle Registration State")
	private String vehicleRegistrationState;
	@ApiModelProperty(value = "cpaCoverisRequired", example = "YES")
	private String cpaCoverisRequired;

	@ApiModelProperty(value = "only for CPACoverDetails details")
	private CPACoverDetails cpaCoverDetails;

	@ApiModelProperty(value = "Technical Discount")
	private Double technicalDiscount;

	@ApiModelProperty(value = "If ncbprevious is 0 then 1, 2-20, 3-25, 4-35, 5-45, 6-50 - Required in ROLLOVER-GetQuote,CalculatePremium", required = true, example = "2")
	private String noClaimBonusPercent;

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

	// DCM-575
	@ApiModelProperty(value = "An optional field needs to be added in the update vehicle call.", required = false, example = "400916d19c13d8c60b17ec5811116f8a")
	private String fastTagId;

	@ApiModelProperty(value = "Possible values are Yes or No", required = true, example = "Yes")
	private String isCarOwnershipChanged;

	@ApiModelProperty(required = true, example = "No", value = "Legal Liability to Driver+Conductor+Cleaner", allowableValues = "Yes, No")
	private String legalliabilitytocoolies;

	@ApiModelProperty(example = "1", allowableValues = "1, 2")
	private String noOfCoolies;
	
	@ApiModelProperty(value = "The Possible Values are 1, 2, 3, 4, 5 and 6", example = "1")
	private String tpLiabilitytoCoolies;

	// UserStory9838
	@ApiModelProperty(value = "Possible values are MIN,MAX,AVG", required = false, example = "MIN")
	private String idvExpe;

	@ApiModelProperty(value = "Possible values are YES or NO", required = false, example = "Yes")
	private String tyreMudguard;

	@ApiModelProperty(value = "The Possible Values are Yes/No.", example = "Yes")
	private String isValidDrivingLicenseAvailable;

	@ApiModelProperty(value = "Gross Vehicle Weight", example = "17000")
	private Double additionalGVW;

	// UserStory12784
	@ApiModelProperty(value = "OEM IDV value", required = false, example = "38433")
	private Double oemIdv;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String geoExtension;
	
	@ApiModelProperty(value = "Compulsory Deductible", required = false, example = "3000")
   	private Double compulsoryDeductible;
    
    @ApiModelProperty(value = "The Possible Values are Yes / No.", required = false, example = "Yes")
   	private String fittedWithAntiTheftDevice;
    
    @ApiModelProperty(value = "NCB Transfer Certificate Details", required = false)
	private NcbTransferData ncbTransferData;

	// Loss Of Income
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String lossOfIncomeCover;

	@ApiModelProperty(value = "Possible values are multiples of 1000", example = "3000")
	private String lossOfIncomeCoverLimit;

	@ApiModelProperty(value = "Possible values are 1,2,3", example = "3")
	private String lossOfIncomeCoverDuration;

	@ApiModelProperty(value = "Possible values are Yes/No", example = "No")
	private String lossOfIncomeTheftLossClaim;

	// Nil Depreciation
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String depreciationWaiver;

	// Wind Shield
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String windShieldGlass;

	// EMI Protector
	@ApiModelProperty(value = "Possible values are off/on", example = "off")
	private String emiProtectorClauseCover;

	@ApiModelProperty(value = "Possible values are only numeric", example = "100")
	private String emiProtectorClauseAmount;

	@ApiModelProperty(value = "Possible values are Yes/No", example = "No")
	private String emiProtectorTheftLossClaim;
	
	@ApiModelProperty(value = "Agricultural Tractors, Non Agricultural Tractors", example = "Agricultural Tractors")
	private String typeOfVehicle;
	
	private String towingChargesCover;
	
	private String towingChargesCover_SI;
	
	@ApiModelProperty(value = "Possible values are 50000, 100000, 150000, 200000", example = "50000")
	private String enhancedPACoverForPaidDriver;
	
	@ApiModelProperty(value = "Possible values are 50000, 100000, 150000, 200000", example = "1500000")
	private String enhancedPACoverForCpa;
	
	@ApiModelProperty(value = "Possible values are 50000, 100000, 150000, 200000", example = "1500000")
	private String implementsAccessories;
	
	@ApiModelProperty(value = "Serial Number of Implements Accessories", example = "")
	private String implementsAccessoriesSNo;

	@ApiModelProperty(value = "Make of Implements Accessories", example = "")
	private String implementsAccessoriesMake;

	@ApiModelProperty(value = "Year Of Manufacture of Implements Accessories", example = "")
	private String implementsAccessoriesYOM;

	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String deathOnlyCover;
	
	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String hospitalizationCover;
	
	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String overTurningCover;
	
	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String farmerProduceCover;

	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String paForFarmersCover;
	
	@ApiModelProperty(value = "Possible values are Yes / No", example = "No")
	private String hireOrRewardCover;
	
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

	public String getNoOfDrivers() {
		return noOfDrivers;
	}

	public void setNoOfDrivers(String noOfDrivers) {
		this.noOfDrivers = noOfDrivers;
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

	public String getNoOfPaiddriverOrCleaner() {
		return noOfPaiddriverOrCleaner;
	}

	public void setNoOfPaiddriverOrCleaner(String noOfPaiddriverOrCleaner) {
		this.noOfPaiddriverOrCleaner = noOfPaiddriverOrCleaner;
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

	public String getNoClaimBonusPercent() {
		return noClaimBonusPercent;
	}

	public void setNoClaimBonusPercent(String noClaimBonusPercent) {
		this.noClaimBonusPercent = noClaimBonusPercent;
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

	public String getBunkCode() {
		return bunkCode;
	}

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

	public String getLegalliabilitytocoolies() {
		return legalliabilitytocoolies;
	}

	public void setLegalliabilitytocoolies(String legalliabilitytocoolies) {
		this.legalliabilitytocoolies = legalliabilitytocoolies;
	}

	public String getNoOfCoolies() {
		return noOfCoolies;
	}

	public void setNoOfCoolies(String noOfCoolies) {
		this.noOfCoolies = noOfCoolies;
	}

	public String getIdvExpe() {
		return idvExpe;
	}

	public void setIdvExpe(String idvExpe) {
		this.idvExpe = idvExpe;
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

	public Double getAdditionalGVW() {
		return additionalGVW;
	}

	public void setAdditionalGVW(Double additionalGVW) {
		this.additionalGVW = additionalGVW;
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

	public Trailers getTrailers() {
		return trailers;
	}

	public void setTrailers(Trailers trailers) {
		this.trailers = trailers;
	}

	public String getTypeOfVehicle() {
		return typeOfVehicle;
	}

	public void setTypeOfVehicle(String typeOfVehicle) {
		this.typeOfVehicle = typeOfVehicle;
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

	public String getEnhancedPACoverForPaidDriver() {
		return enhancedPACoverForPaidDriver;
	}

	public void setEnhancedPACoverForPaidDriver(String enhancedPACoverForPaidDriver) {
		this.enhancedPACoverForPaidDriver = enhancedPACoverForPaidDriver;
	}

	public String getEnhancedPACoverForCpa() {
		return enhancedPACoverForCpa;
	}

	public void setEnhancedPACoverForCpa(String enhancedPACoverForCpa) {
		this.enhancedPACoverForCpa = enhancedPACoverForCpa;
	}

	public String getImplementsAccessories() {
		return implementsAccessories;
	}

	public void setImplementsAccessories(String implementsAccessories) {
		this.implementsAccessories = implementsAccessories;
	}

	public String getDeathOnlyCover() {
		return deathOnlyCover;
	}

	public void setDeathOnlyCover(String deathOnlyCover) {
		this.deathOnlyCover = deathOnlyCover;
	}

	public String getHospitalizationCover() {
		return hospitalizationCover;
	}

	public void setHospitalizationCover(String hospitalizationCover) {
		this.hospitalizationCover = hospitalizationCover;
	}

	public String getOverTurningCover() {
		return overTurningCover;
	}

	public void setOverTurningCover(String overTurningCover) {
		this.overTurningCover = overTurningCover;
	}

	public String getFarmerProduceCover() {
		return farmerProduceCover;
	}

	public void setFarmerProduceCover(String farmerProduceCover) {
		this.farmerProduceCover = farmerProduceCover;
	}

	public String getPaForFarmersCover() {
		return paForFarmersCover;
	}

	public void setPaForFarmersCover(String paForFarmersCover) {
		this.paForFarmersCover = paForFarmersCover;
	}

	public String getHireOrRewardCover() {
		return hireOrRewardCover;
	}

	public void setHireOrRewardCover(String hireOrRewardCover) {
		this.hireOrRewardCover = hireOrRewardCover;
	}

	public String getImplementsAccessoriesSNo() {
		return implementsAccessoriesSNo;
	}

	public void setImplementsAccessoriesSNo(String implementsAccessoriesSNo) {
		this.implementsAccessoriesSNo = implementsAccessoriesSNo;
	}

	public String getImplementsAccessoriesMake() {
		return implementsAccessoriesMake;
	}

	public void setImplementsAccessoriesMake(String implementsAccessoriesMake) {
		this.implementsAccessoriesMake = implementsAccessoriesMake;
	}

	public String getImplementsAccessoriesYOM() {
		return implementsAccessoriesYOM;
	}

	public void setImplementsAccessoriesYOM(String implementsAccessoriesYOM) {
		this.implementsAccessoriesYOM = implementsAccessoriesYOM;
	}

	public String getTpLiabilitytoCoolies() {
		return tpLiabilitytoCoolies;
	}

	public void setTpLiabilitytoCoolies(String tpLiabilitytoCoolies) {
		this.tpLiabilitytoCoolies = tpLiabilitytoCoolies;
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
}
