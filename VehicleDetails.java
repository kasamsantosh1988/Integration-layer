package com.xerago.rsa.dto.privatecar.request;

import org.apache.commons.lang3.builder.DiffBuilder;
import org.apache.commons.lang3.builder.DiffResult;
import org.apache.commons.lang3.builder.Diffable;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

public class VehicleDetails implements Diffable<VehicleDetails> {
	
	//Vehicle Details Section
	@ApiModelProperty(value = "Manufacture Year of the vehicle", required = true, example = "2015")
	private String yearOfManufacture;
	
	@ApiModelProperty(value = "Vehicle registeration city", required = true, example = "CHENNAI")
	private String carRegisteredCity;
	
	@ApiModelProperty(value = "A region of car registeration city", required = true, example = "South Region")
	private String region;
	
	@ApiModelProperty(value = "Registeration Date of vehicle", required = true, example = "19/07/2015")
	private String vehicleregDate;
	
	@ApiModelProperty(value = "Previous Policy Expiry Date of existing policy", required = true, example = "20/07/2017")
	private String previousPolicyExpiryDate;
	
	@ApiModelProperty(value = "Manufacturer Name of Vehicle - Required in GetQuote,CalculatePremium", required = true, example = "SKODA")
	private String vehicleManufacturerName;
	
	@ApiModelProperty(value = "A Model Name of vehicle", required = true, example = "Alto 800 LXI Anniversary Edition - 5 Seater")
	private String modelName;
	

	@ApiModelProperty(value = "Model code of vehicle for 225 server-ZWTV223 , UAT-CMH2146 - Required in GetQuote,CalculatePremium", required = true, example = "ZWTV223")
	private String vehicleModelCode;
	
	@ApiModelProperty(value = "Type of Cover", example ="LiabilityOnly")
	private String typeOfCover;
	
	@ApiModelProperty(value = "Policy terms like 1,2, 3,...", example = "1")
	private String policyTerm;

	@ApiModelProperty(value = "Engine Capacity", required = true, example = "796 CC")
	private String engineCapacityAmount;
	
	@ApiModelProperty(value = "Default value is 1", required = true, example = "1")
	private Integer drivingExperience;
	
	private Integer averageMonthlyMileageRun;
	
	@ApiModelProperty(value = "Original IDV - Required in CalculatePremium", required = true, example = "500000")
	private String original_idv;
	
	@ApiModelProperty(value = "2year Original IDV - Required in CalculatePremium", required = true, example = "500000")
	private String original_idv_2year;
	
	@ApiModelProperty(value = "3year Original IDV - Required in CalculatePremium", required = true, example = "500000")
	private String original_idv_3year;
	
	@ApiModelProperty(value = "Possible values are -30%, -25%, -20%, -15%, -10%, -5%, 5%, 10%, 15%, 20%, 25%, 30%", required = true, example = "30")
	private String modify_your_idv;
	
	@ApiModelProperty(value = "Modified IDV Value", required = true, example = "500000")
	private String modified_idv_value;
	
	@ApiModelProperty(value = "2year Modified IDV Value", required = true, example = "500000")
	private String modified_idv_2year_value;
	
	@ApiModelProperty(value = "3year Modified IDV Value", required = true, example = "500000")
	private String modified_idv_3year_value;
	
	@ApiModelProperty(value = "Possible values are Individual,Company - Required in CalculatePremium", required = true, example = "Company")
	private String vehicleRegisteredInTheNameOf;
	
	@ApiModelProperty(value = "If Vehicle Registered in Name of 'Company' then its Required", required = false, example = "xyz")
	private String companyNameForCar;
	
	@ApiModelProperty(value = "Possible values are Yes or No", required = true, example = "Yes")
	private String isBiFuelKit;
	
	@ApiModelProperty(value = "Possible values are InBuilt or Add On", required = true, example = "InBuilt")
	private String isBiFuelKitYes;
	private String addonValue;
	
	@ApiModelProperty(value = "Fuel Type of vehicle", required = true, example = "Petrol")
	private String fuelType;
	
	@ApiModelProperty(value = "Vehicle Mostly Driven On", required = true, example = "City roads")
	private String vehicleMostlyDrivenOn;
	
	@ApiModelProperty(value = "Possible values are Yes or No", required = true, example = "No")
	private String automobileAssociationMembership;
	
	@ApiModelProperty(value = "Possible values are Yes or No", required = true, example = "Yes")
	private String isCarOwnershipChanged; 
	
	//Previous Policy Details Section
	@ApiModelProperty(value = "For Rollover privatecar value is true and for Brandnew privatecar is false.", required = true, example = "false")
	private String isPreviousPolicyHolder;
	
	@ApiModelProperty(value = "Possible value is Comprehensive", required = true, example = "Comprehensive")
	private String previousPolicyType;
	
	@ApiModelProperty(value = "Previous Policy No of existing policy", required = true, example = "4456456456")
	private String previuosPolicyNumber;
	
	@ApiModelProperty(value = "Previous Insurer Name of existing policy", required = true, example = "BAJAJ ALLIANZ GENERAL INSURANCE COMPANY LTD")
	private String previousInsurerName;
	
	@ApiModelProperty(value = "Previous Insurer Address of existing policy", required = true, example = "BAJAJ ALLIANZ GENERAL INSURANCE COMPANY LTD, n10 xyz street, xycity, zstate")
	private String previousinsurersCorrectAddress;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String claimsMadeInPreviousPolicy;
	
	@ApiModelProperty(value = "If ncbprevious is 0 then 1, 2-20, 3-25, 4-35, 5-45, 6-50", required = true, example = "2")
	private String noClaimBonusPercent;
	
	@ApiModelProperty(value = "A value of current year NCB. If ncbprevious is 0 then current year is 20(0-20), 20-25, 25-35, 35-45, 45-50, 50-50", required = true, example = "50")
	private String ncbcurrent;
	
	@ApiModelProperty(value = "If claimsMadeInPreviousPolicy is Yes then value is required. Possible values are 1,2,3,4,5", required = true, example = "0")
	private String claimsReported;
	
	@ApiModelProperty(value = "If claimsMadeInPreviousPolicy is Yes then value is required", required = false, example = "0")
	private String claimAmountReceived;
	
	@ApiModelProperty(value = "Possible Values are 0, 20, 25, 35, 45, 50", required = true, example = "40")
	private String ncbprevious;
	
	/*Choose Popular Add-on Covers Section*/
	@ApiModelProperty(value = "Possible values are 0, 500, 750, 1000, 1500, 3000", required = true, example = "0")
	private String voluntarydeductible;

	//Key Replacement 1
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnKeyReplacement;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String keyreplacement;

	//Depreciation Waiver 2
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnDepreciation;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String depreciationWaiver;

	//Wind Shield Glass 3
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnWindShield;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String windShieldGlass;
	
	//Engine Protector 4
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnProtector;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String engineprotector;
	
	//NCB Protector 5
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnNCBProtector;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String ncbprotector;
	
	//RoadTax 6
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnRoadTax;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String registrationchargesRoadtax;
	
	//Spare Car Covers 7
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnSpareCar;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String spareCar;
	
	private String spareCarLimit;
	//Full Invoice Price Insurance Covers 8
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnInvoicePrice;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String invoicePrice;
	//Loss of Baggage 9
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnLossOfBaggage;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String lossOfBaggage;
	
	@ApiModelProperty(value = "Possible values are 0, 30000, 50000, 100000", required = true, example = "50000")
	private String valueOfLossOfBaggage;
	
	//Covers Section
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String cover_dri_othr_car_ass;
	
	@ApiModelProperty(value = "Possible values are 0, 30000, 50000, 100000", required = true, example = "50000")
	private String personalaccidentcoverforunnamedpassengers;
	
	@ApiModelProperty(value = "Possible values are 0, 50000 and 100000", required = true, example = "50000")
	private String accidentcoverforpaiddriver;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String legalliabilitytopaiddriver;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String legalliabilitytoemployees; //Based on company or individual
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String fibreglass;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = false, example = "Yes")
	private String cover_elec_acc;
	
	@ApiModelProperty(value = "Possible values are claim amount", required = false, example = "1000")
	private String valueofelectricalaccessories;
	
	@ApiModelProperty(value = "Vehicle Details", required = true, example = "")
	private NonElectricalAccessories nonElectricalAccesories;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = false, example = "Yes")
	private String cover_non_elec_acc;
	
	@ApiModelProperty(value = "Possible values are claim amount", required = false, example = "1000")
	private String valueofnonelectricalaccessories;
	
	@ApiModelProperty(value = "A Array of ElectricalAccessories", required = true, example = "")
	private ElectricalAccessories electricalAccessories;
	
	//Additional Details Section
	@ApiModelProperty(value = "A Registeration Number of the vehicle", required = true, example = "TN 01 AB 1234")
	private String registrationNumber; 
	
	@ApiModelProperty(value = "A Engine Number of the vehicle", required = true, example = "3312312312")
	private String engineNumber;
	
	@ApiModelProperty(value = "A Chassis Number of the vehicle", required = true, example = "31823114312")
	private String chassisNumber;
	
	@ApiModelProperty(value = "Is the Vehicle Financed as Yes, then value is required.", required = true, example = "Reliance")
	private String financierName;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
	private String isCarFinanced;
	
	@ApiModelProperty(value = "Is the Vehicle Financed as Yes, then value is required. Possible values are Hypothecation, Hire purchase, Lease", required = true, example = "Hypothecation")
	private String isCarFinancedValue;
	
	private String versionNo;
	
	@ApiModelProperty(value = "Flexi Plan", required = true, example = "Flexi Plan")
	private String planOpted;
	
	@ApiModelProperty(value = "A value is privatePassengerCar", required = true, example = "privatePassengerCar")
	private String vehicleSubLine;
	
	@ApiModelProperty(value = "Vehicle Details", required = false)
	private String leadType;
	
	@ApiModelProperty(value = "", required = false, example = "")
	private String searchEngine;
	
	@ApiModelProperty(value = "For Rollover, a value is 'RolloverCar'. For Brandnew, a value is BrandNewCar", required = true, example = "RolloverCar")
	private String ProductName;
	
	@ApiModelProperty(value = "Policy End Date...", required = true, example = "13/07/2018")
	private String policyED;
	
	@ApiModelProperty(value = "Policy Start Date...", required = true, example = "13/07/2017")
	private String policySD;
	
	@ApiModelProperty(value = "The Possible Values are Yes/No.", required = true, example = "Yes")
	private String towingChargesCover;
	
	@ApiModelProperty(value = "If 'towingChargesCover' field is 'Yes' the field is required. (Possible Values are 500,1000,1500)", required = false, example = "1500")
	private String towingChargesCover_SI;
	
	@ApiModelProperty(value = "The Possible Values are Yes/No.", required = true, example = "No")
	private String isBreakinInsurance;
	
	@ApiModelProperty(value = "The Possible Values are Yes/No.", required = true, example = "No")
	private String isUsedCar;

	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "true")
	private String hdnTyreCover;
	
	@ApiModelProperty(value = "Possible values are on/off", required = true, example = "on")
	private String tyreCover;


	@ApiModelProperty(value = "technicalDiscount", example = "10", required = false)
	private Double technicalDiscount;
	
	@ApiModelProperty(value = "hdtDiscount", example = "10", required = false)
	private Double hdtDiscount;

	@ApiModelProperty(value = "1 or 3 for Bundled Longterm and Policy Term for other than Bundled Longterm", example = "1")
	private int cpaPolicyTerm;

	@ApiModelProperty(value = "If 'isVehicleInspected' field is 'Yes' or 'No' the field is required.",example = "Yes")
	private String isVehicleInspected;
	
	@ApiModelProperty(value="VehicleInspectionDate is for BreakinInsurance.",example="22/04/2017 04:00:00")
	private String vehicleInspectionDate;

	@JsonProperty("VIRNumber")
	private String virNumber;
	
	@ApiModelProperty(value="cpaCoverisRequired",example="YES")
	private String cpaCoverisRequired;
	
	@ApiModelProperty(value = "only for CPACoverDetails details")
	private CPACoverDetails cpaCoverDetails;
	
	@ApiModelProperty(value = "Addon Cover details for Rollover Car", example = "DepreciationWaiver, WindShieldGlass")
	private String addOnsOptedInPreviousPolicy;
	
	@ApiModelProperty(value = "only for CPACoverDetails details, Use Integer or Decimal Value only", example = "1500000")
	private Double cpaSumInsured;
	
	@ApiModelProperty(value = "Apply Bundle discount in calculate premium.", example = "Yes", required = false)
	private String isBundleDiscountApply;
	
	
	@ApiModelProperty(value = "Apply Bundle discount in calculate premium.", example = "0", required = false)
	private Long tppdLimit;
	
	@ApiModelProperty(value = "Default value is Yes if No flow should block in the update vehicle call.", required = true, example = "false")
	private String ValidPUCAvailable;
	
	@ApiModelProperty(value = "An optional field needs to be added in the update vehicle call.", required = false, example = "false")
	private String PUCnumber;
	
	//DCM-575
	@ApiModelProperty(value = "An optional field needs to be added in the update vehicle call.", required = false, example = "400916d19c13d8c60b17ec5811116f8a")
	private String fastTagId;
	
	@ApiModelProperty(value = "We need to validate with the inception date of the policy and it should be greater than inception date.", required = false, example = "false")
	private String PUCValidUpto;
	
	@ApiModelProperty(value = "RTO Name")
	private String rtoName;
	
	@ApiModelProperty(value = "Bunk Code")
	private String bunkCode;
	
	@ApiModelProperty(value = "ARR discount",  example = "0.2")
	private String arr;
	
	//DCM-619
	
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnRoadSideAssistanceCover;
		
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String roadSideAssistanceCover;
		
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan1;
		
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan2;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan3;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan4;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan5;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan7;

	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String roadSideAssistancePlan8;

	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String directableDiscount;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String hybridElectricCarShield;
		
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String hybridElectricCarWithoutDeductible;
		
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String hybridElectricCarWithDeductible1500;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String hybridElectricCarWithDeductible6500;

	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String consumableCover;

	@ApiModelProperty(value = "attribute1", example = "ASD23ED")
	private String attribute1;
	@ApiModelProperty(value = "attribute2", example = "ASD23ED")
	private String attribute2;
	@ApiModelProperty(value = "attribute3", example = "ASD23ED")
	private String attribute3;
	@ApiModelProperty(value = "attribute4", example = "ASD23ED")
	private String attribute4;
	@ApiModelProperty(value = "attribute5", example = "ASD23ED")
	private String attribute5;
	@ApiModelProperty(value = "attribute6", example = "ASD23ED")
	private String attribute6;
	@ApiModelProperty(value = "attribute7", example = "ASD23ED")
	private String attribute7;
	@ApiModelProperty(value = "attribute8", example = "ASD23ED")
	private String attribute8;
	@ApiModelProperty(value = "attribute9", example = "ASD23ED")
	private String attribute9;
	@ApiModelProperty(value = "attribute10", example = "ASD23ED")
	private String attribute10;
	
	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
	private boolean hdnVehicleReplacementCover;
	
	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
	private String vehicleReplacementCover;
	
	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String fullInvoicePrice;
	
	@ApiModelProperty(value = "Possible values are Yes/No, including 'Full Invoice Price + Road Tax'", required = true, example = "No")
	private String fullInvoicePriceRoadtax;
	
	@ApiModelProperty(value = "Possible values are Yes/No, including 'Full Invoice Price + Road Tax + Registration charges'", required = true, example = "No")
	private String fullInvoicePriceRegCharges;
	
	@ApiModelProperty(value = "Possible values are Yes/No, including 'Full Invoice Price + Road Tax and registration charges + Insurance Cost'", required = true, example = "No")
	private String fullInvoicePriceInsuranceCost;
	
	@ApiModelProperty(value="Possible values are Yes / No",example="No")
	private String nilDepVIR;
	
	@ApiModelProperty(value="Possible values are Yes / No",example="No")
	private String engineProtectorVIR;
	
	//UserStory9838
	@ApiModelProperty(value = "Possible values are MIN,MAX,AVG", required = false, example = "MIN")
	private String idvExpe;
	
	@ApiModelProperty(value = "The Possible Values are Yes/No.",example = "Yes")
	private String isValidDrivingLicenseAvailable;
	
	@ApiModelProperty(value = "Possible values are 1,2,3 and so on till 99", required = false, example = "1")
	private String ownerSerialNumber;
	
	//UserStory12784
    @ApiModelProperty(value = "OEM IDV value", required = false, example = "38433")
    private Double oemIdv;

    @ApiModelProperty(value = "The Possible Values are Yes / No.", required = false, example = "Yes")
   	private String fittedWithAntiTheftDevice;
    
    @ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "No")
	private String geoExtension;
    
    @ApiModelProperty(value = "Pay as you Drive addon values", required = false)
	private PayAsYouDrive payasYouDrive;
    
    @ApiModelProperty(value = "NCB Transfer Certificate Details", required = false)
	private NcbTransferData ncbTransferData;
    
    //DCM-94
  	@ApiModelProperty(value = "Additional Discount")
  	private double addlDiscount;

  	@ApiModelProperty(value = "The Possible Values are Yes / No.", required = false, example = "Yes")
  	private String physicallyChallenged;

  	@ApiModelProperty(example = "1", allowableValues = "1, 2")
  	private String noOfDrivers;

  	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
  	private String evProtection;

  	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
  	private String evProtectionPlan1;

  	@ApiModelProperty(value = "Possible values are Yes/No", required = true, example = "Yes")
  	private String evProtectionPlan2;

  	@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
  	private boolean hdnEmergencyMedical;

  	@ApiModelProperty(value = "Possible values are off/on", required = true, example = "off")
  	private String emergencyMedical;


  	@ApiModelProperty(value = "Purchased Value",  example = "1000000")
  	private String emergencyMedicalLimit;

  	public VehicleDetails() {
		super();
	}
	
	public Double getTechnicalDiscount() {
		return technicalDiscount;
	}
	public void setTechnicalDiscount(Double technicalDiscount) {
		this.technicalDiscount = technicalDiscount;
	}
	public Double getHdtDiscount() {
		return hdtDiscount;
	}

	public void setHdtDiscount(Double hdtDiscount) {
		this.hdtDiscount = hdtDiscount;
	}
	
	public String getPolicyTerm() {
		return policyTerm;
	}
	public void setPolicyTerm(String policyTerm) {
		this.policyTerm = policyTerm;
	}
	public String getTypeOfCover() {
		return typeOfCover;
	}
	public void setTypeOfCover(String typeOfCover) {
		this.typeOfCover = typeOfCover;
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
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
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
	public String getVehicleManufacturerName() {
		return vehicleManufacturerName;
	}
	public void setVehicleManufacturerName(String vehicleManufacturerName) {
		this.vehicleManufacturerName = vehicleManufacturerName;
	}
	public String getModelName() {
		return modelName;
	}
	public void setModelName(String modelName) {
		this.modelName = modelName;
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
	public Integer getDrivingExperience() {
		return drivingExperience;
	}
	public void setDrivingExperience(Integer drivingExperience) {
		this.drivingExperience = drivingExperience;
	}
	public Integer getAverageMonthlyMileageRun() {
		return averageMonthlyMileageRun;
	}
	public void setAverageMonthlyMileageRun(Integer averageMonthlyMileageRun) {
		this.averageMonthlyMileageRun = averageMonthlyMileageRun;
	}
	public String getOriginal_idv() {
		return original_idv;
	}
	public void setOriginal_idv(String original_idv) {
		this.original_idv = original_idv;
	}
	public String getModify_your_idv() {
		return modify_your_idv;
	}
	public void setModify_your_idv(String modify_your_idv) {
		this.modify_your_idv = modify_your_idv;
	}
	public String getModified_idv_value() {
		return modified_idv_value;
	}
	public void setModified_idv_value(String modified_idv_value) {
		this.modified_idv_value = modified_idv_value;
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
	public String getIsBiFuelKitYes() {
		return isBiFuelKitYes;
	}
	public void setIsBiFuelKitYes(String isBiFuelKitYes) {
		this.isBiFuelKitYes = isBiFuelKitYes;
	}
	public String getAddonValue() {
		return addonValue;
	}
	public void setAddonValue(String addonValue) {
		this.addonValue = addonValue;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	public String getVehicleMostlyDrivenOn() {
		return vehicleMostlyDrivenOn;
	}
	public void setVehicleMostlyDrivenOn(String vehicleMostlyDrivenOn) {
		this.vehicleMostlyDrivenOn = vehicleMostlyDrivenOn;
	}
	public String getAutomobileAssociationMembership() {
		return automobileAssociationMembership;
	}
	public void setAutomobileAssociationMembership(String automobileAssociationMembership) {
		this.automobileAssociationMembership = automobileAssociationMembership;
	}
	public String getIsCarOwnershipChanged() {
		return isCarOwnershipChanged;
	}
	public void setIsCarOwnershipChanged(String isCarOwnershipChanged) {
		this.isCarOwnershipChanged = isCarOwnershipChanged;
	}
	public String getIsPreviousPolicyHolder() {
		return isPreviousPolicyHolder;
	}
	public void setIsPreviousPolicyHolder(String isPreviousPolicyHolder) {
		this.isPreviousPolicyHolder = isPreviousPolicyHolder;
	}
	public String getPreviousPolicyType() {
		return previousPolicyType;
	}
	public void setPreviousPolicyType(String previousPolicyType) {
		this.previousPolicyType = previousPolicyType;
	}
	public String getPreviuosPolicyNumber() {
		return previuosPolicyNumber;
	}
	public void setPreviuosPolicyNumber(String previuosPolicyNumber) {
		this.previuosPolicyNumber = previuosPolicyNumber;
	}
	public String getPreviousInsurerName() {
		return previousInsurerName;
	}
	public void setPreviousInsurerName(String previousInsurerName) {
		this.previousInsurerName = previousInsurerName;
	}
	public String getPreviousinsurersCorrectAddress() {
		return previousinsurersCorrectAddress;
	}
	public void setPreviousinsurersCorrectAddress(String previousinsurersCorrectAddress) {
		this.previousinsurersCorrectAddress = previousinsurersCorrectAddress;
	}
	public String getClaimsMadeInPreviousPolicy() {
		return claimsMadeInPreviousPolicy;
	}
	public void setClaimsMadeInPreviousPolicy(String claimsMadeInPreviousPolicy) {
		this.claimsMadeInPreviousPolicy = claimsMadeInPreviousPolicy;
	}
	public String getNoClaimBonusPercent() {
		return noClaimBonusPercent;
	}
	public void setNoClaimBonusPercent(String noClaimBonusPercent) {
		this.noClaimBonusPercent = noClaimBonusPercent;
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
	public String getVoluntarydeductible() {
		return voluntarydeductible;
	}
	public void setVoluntarydeductible(String voluntarydeductible) {
		this.voluntarydeductible = voluntarydeductible;
	}
	public boolean getHdnKeyReplacement() {
		return hdnKeyReplacement;
	}
	public void setHdnKeyReplacement(boolean hdnKeyReplacement) {
		this.hdnKeyReplacement = hdnKeyReplacement;
	}
	public String getKeyreplacement() {
		return keyreplacement;
	}
	public void setKeyreplacement(String keyreplacement) {
		this.keyreplacement = keyreplacement;
	}
	public boolean getHdnDepreciation() {
		return hdnDepreciation;
	}
	public void setHdnDepreciation(boolean hdnDepreciation) {
		this.hdnDepreciation = hdnDepreciation;
	}
	public String getDepreciationWaiver() {
		return depreciationWaiver;
	}
	public void setDepreciationWaiver(String depreciationWaiver) {
		this.depreciationWaiver = depreciationWaiver;
	}
	public boolean getHdnWindShield() {
		return hdnWindShield;
	}
	public void setHdnWindShield(boolean hdnWindShield) {
		this.hdnWindShield = hdnWindShield;
	}
	public String getWindShieldGlass() {
		return windShieldGlass;
	}
	public void setWindShieldGlass(String windShieldGlass) {
		this.windShieldGlass = windShieldGlass;
	}
	public boolean getHdnProtector() {
		return hdnProtector;
	}
	public void setHdnProtector(boolean hdnProtector) {
		this.hdnProtector = hdnProtector;
	}
	public String getEngineprotector() {
		return engineprotector;
	}
	public void setEngineprotector(String engineprotector) {
		this.engineprotector = engineprotector;
	}
	public boolean getHdnNCBProtector() {
		return hdnNCBProtector;
	}
	public void setHdnNCBProtector(boolean hdnNCBProtector) {
		this.hdnNCBProtector = hdnNCBProtector;
	}
	public String getNcbprotector() {
		return ncbprotector;
	}
	public void setNcbprotector(String ncbprotector) {
		this.ncbprotector = ncbprotector;
	}
	public boolean getHdnRoadTax() {
		return hdnRoadTax;
	}
	public void setHdnRoadTax(boolean hdnRoadTax) {
		this.hdnRoadTax = hdnRoadTax;
	}
	public String getRegistrationchargesRoadtax() {
		return registrationchargesRoadtax;
	}
	public void setRegistrationchargesRoadtax(String registrationchargesRoadtax) {
		this.registrationchargesRoadtax = registrationchargesRoadtax;
	}
	public boolean getHdnSpareCar() {
		return hdnSpareCar;
	}
	public void setHdnSpareCar(boolean hdnSpareCar) {
		this.hdnSpareCar = hdnSpareCar;
	}
	public String getSpareCar() {
		return spareCar;
	}
	public void setSpareCar(String spareCar) {
		this.spareCar = spareCar;
	}
	public String getSpareCarLimit() {
		return spareCarLimit;
	}
	public void setSpareCarLimit(String spareCarLimit) {
		this.spareCarLimit = spareCarLimit;
	}
	public boolean getHdnInvoicePrice() {
		return hdnInvoicePrice;
	}
	public void setHdnInvoicePrice(boolean hdnInvoicePrice) {
		this.hdnInvoicePrice = hdnInvoicePrice;
	}
	public String getInvoicePrice() {
		return invoicePrice;
	}
	public void setInvoicePrice(String invoicePrice) {
		this.invoicePrice = invoicePrice;
	}
	public boolean getHdnLossOfBaggage() {
		return hdnLossOfBaggage;
	}
	public void setHdnLossOfBaggage(boolean hdnLossOfBaggage) {
		this.hdnLossOfBaggage = hdnLossOfBaggage;
	}
	public String getLossOfBaggage() {
		return lossOfBaggage;
	}
	public void setLossOfBaggage(String lossOfBaggage) {
		this.lossOfBaggage = lossOfBaggage;
	}
	public String getValueOfLossOfBaggage() {
		return valueOfLossOfBaggage;
	}
	public void setValueOfLossOfBaggage(String valueOfLossOfBaggage) {
		this.valueOfLossOfBaggage = valueOfLossOfBaggage;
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
	public String getFinancierName() {
		return financierName;
	}
	public void setFinancierName(String financierName) {
		this.financierName = financierName;
	}
	public String getIsCarFinanced() {
		return isCarFinanced;
	}
	public void setIsCarFinanced(String isCarFinanced) {
		this.isCarFinanced = isCarFinanced;
	}
	public String getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	public String getPlanOpted() {
		return planOpted;
	}
	public void setPlanOpted(String planOpted) {
		this.planOpted = planOpted;
	}
	public String getVehicleSubLine() {
		return vehicleSubLine;
	}
	public void setVehicleSubLine(String vehicleSubLine) {
		this.vehicleSubLine = vehicleSubLine;
	}
	public String getLeadType() {
		return leadType;
	}
	public void setLeadType(String leadType) {
		this.leadType = leadType;
	}
	public String getSearchEngine() {
		return searchEngine;
	}
	public void setSearchEngine(String searchEngine) {
		this.searchEngine = searchEngine;
	}
	public String getPolicyED() {
		return policyED;
	}
	public void setPolicyED(String policyED) {
		this.policyED = policyED;
	}
	
	public String getPolicySD() {
		return policySD;
	}
	public void setPolicySD(String policySD) {
		this.policySD = policySD;
	}
	@JsonProperty("ProductName")
	public String getProductName() {
		System.out.println("getProductName1:: " + ProductName);
		return ProductName;
	}
	@JsonProperty("ProductName")
	public void setProductName(String ProductName) {
		System.out.println("setProductName1:: " + ProductName);
		this.ProductName = ProductName;
	}
	
	public String getCover_dri_othr_car_ass() {
		return cover_dri_othr_car_ass;
	}
	public void setCover_dri_othr_car_ass(String cover_dri_othr_car_ass) {
		this.cover_dri_othr_car_ass = cover_dri_othr_car_ass;
	}
	public String getCover_elec_acc() {
		return cover_elec_acc;
	}
	public void setCover_elec_acc(String cover_elec_acc) {
		this.cover_elec_acc = cover_elec_acc;
	}
	public String getValueofelectricalaccessories() {
		return valueofelectricalaccessories;
	}
	public void setValueofelectricalaccessories(String valueofelectricalaccessories) {
		this.valueofelectricalaccessories = valueofelectricalaccessories;
	}
	public NonElectricalAccessories getNonElectricalAccesories() {
		return nonElectricalAccesories;
	}
	public void setNonElectricalAccesories(NonElectricalAccessories nonElectricalAccesories) {
		this.nonElectricalAccesories = nonElectricalAccesories;
	}
	public String getCover_non_elec_acc() {
		return cover_non_elec_acc;
	}
	public void setCover_non_elec_acc(String cover_non_elec_acc) {
		this.cover_non_elec_acc = cover_non_elec_acc;
	}
	public String getValueofnonelectricalaccessories() {
		return valueofnonelectricalaccessories;
	}
	public void setValueofnonelectricalaccessories(String valueofnonelectricalaccessories) {
		this.valueofnonelectricalaccessories = valueofnonelectricalaccessories;
	}
	public ElectricalAccessories getElectricalAccessories() {
		return electricalAccessories;
	}
	public void setElectricalAccessories(ElectricalAccessories electricalAccessories) {
		this.electricalAccessories = electricalAccessories;
	}
	public String getPersonalaccidentcoverforunnamedpassengers() {
		return personalaccidentcoverforunnamedpassengers;
	}
	public void setPersonalaccidentcoverforunnamedpassengers(String personalaccidentcoverforunnamedpassengers) {
		this.personalaccidentcoverforunnamedpassengers = personalaccidentcoverforunnamedpassengers;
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
	public String getLegalliabilitytoemployees() {
		return legalliabilitytoemployees;
	}
	public void setLegalliabilitytoemployees(String legalliabilitytoemployees) {
		this.legalliabilitytoemployees = legalliabilitytoemployees;
	}
	public String getFibreglass() {
		return fibreglass;
	}
	public void setFibreglass(String fibreglass) {
		this.fibreglass = fibreglass;
	}
	public String getIsCarFinancedValue() {
		return isCarFinancedValue;
	}
	public void setIsCarFinancedValue(String isCarFinancedValue) {
		this.isCarFinancedValue = isCarFinancedValue;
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
	public String getIsBreakinInsurance() {
		return isBreakinInsurance;
	}
	public void setIsBreakinInsurance(String isBreakinInsurance) {
		this.isBreakinInsurance = isBreakinInsurance;
	}
	public String getIsUsedCar() {
		return isUsedCar;
	}
	public void setIsUsedCar(String isUsedCar) {
		this.isUsedCar = isUsedCar;
	}
	public String getHdnTyreCover() {
		return hdnTyreCover;
	}
	public void setHdnTyreCover(String hdnTyreCover) {
		this.hdnTyreCover = hdnTyreCover;
	}
	public String getTyreCover() {
		return tyreCover;
	}
	public void setTyreCover(String tyreCover) {
		this.tyreCover = tyreCover;
	}
	public int getCpaPolicyTerm() {
		return cpaPolicyTerm;
	}
	public void setCpaPolicyTerm(int cpaPolicyTerm) {
		this.cpaPolicyTerm = cpaPolicyTerm;
	}

	public String getIsVehicleInspected() {
		return isVehicleInspected;
	}
	public void setIsVehicleInspected(String isVehicleInspected) {
		this.isVehicleInspected = isVehicleInspected;
	}
	public String getVehicleInspectionDate() {
		return vehicleInspectionDate;
	}
	public void setVehicleInspectionDate(String vehicleInspectionDate) {
		this.vehicleInspectionDate = vehicleInspectionDate;
	}
	public String getVirNumber() {
		return virNumber;
	}
	public void setVirNumber(String virNumber) {
		this.virNumber = virNumber;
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
	public String getAddOnsOptedInPreviousPolicy() {
		return addOnsOptedInPreviousPolicy;
	}
	public void setAddOnsOptedInPreviousPolicy(String addOnsOptedInPreviousPolicy) {
		this.addOnsOptedInPreviousPolicy = addOnsOptedInPreviousPolicy;
	}

	public String getOriginal_idv_2year() {
		return original_idv_2year;
	}

	public void setOriginal_idv_2year(String original_idv_2year) {
		this.original_idv_2year = original_idv_2year;
	}

	public String getOriginal_idv_3year() {
		return original_idv_3year;
	}

	public void setOriginal_idv_3year(String original_idv_3year) {
		this.original_idv_3year = original_idv_3year;
	}

	public String getModified_idv_2year_value() {
		return modified_idv_2year_value;
	}

	public void setModified_idv_2year_value(String modified_idv_2year_value) {
		this.modified_idv_2year_value = modified_idv_2year_value;
	}

	public String getModified_idv_3year_value() {
		return modified_idv_3year_value;
	}

	public void setModified_idv_3year_value(String modified_idv_3year_value) {
		this.modified_idv_3year_value = modified_idv_3year_value;
	}

	public Double getCpaSumInsured() {
		return cpaSumInsured;
	}

	public void setCpaSumInsured(Double cpaSumInsured) {
		this.cpaSumInsured = cpaSumInsured;
	}
	
	public String getIsBundleDiscountApply() {
		return isBundleDiscountApply;
	}

	public void setIsBundleDiscountApply(String isBundleDiscountApply) {
		this.isBundleDiscountApply = isBundleDiscountApply;
	}

	public Long getTppdLimit() {
		return tppdLimit;
	}

	public void setTppdLimit(Long tppdLimit) {
		this.tppdLimit = tppdLimit;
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

public String getRtoName() {
	return rtoName;
	}
	
	public void setRtoName(String rtoName) {
		this.rtoName = rtoName;
	}
	public String getArr() {
		return arr;
	}

	public void setArr(String arr) {
		this.arr = arr;
	}

	public String getAttribute1() {
		return attribute1;
	}

	public void setAttribute1(String attribute1) {
		this.attribute1 = attribute1;
	}

	public String getAttribute2() {
		return attribute2;
	}

	public void setAttribute2(String attribute2) {
		this.attribute2 = attribute2;
	}

	public String getAttribute3() {
		return attribute3;
	}

	public void setAttribute3(String attribute3) {
		this.attribute3 = attribute3;
	}

	public String getAttribute4() {
		return attribute4;
	}

	public void setAttribute4(String attribute4) {
		this.attribute4 = attribute4;
	}

	public String getAttribute5() {
		return attribute5;
	}

	public void setAttribute5(String attribute5) {
		this.attribute5 = attribute5;
	}

	public String getAttribute6() {
		return attribute6;
	}

	public void setAttribute6(String attribute6) {
		this.attribute6 = attribute6;
	}

	public String getAttribute7() {
		return attribute7;
	}

	public void setAttribute7(String attribute7) {
		this.attribute7 = attribute7;
	}

	public String getAttribute8() {
		return attribute8;
	}

	public void setAttribute8(String attribute8) {
		this.attribute8 = attribute8;
	}

	public String getAttribute9() {
		return attribute9;
	}

	public void setAttribute9(String attribute9) {
		this.attribute9 = attribute9;
	}

	public String getAttribute10() {
		return attribute10;
	}

	public void setAttribute10(String attribute10) {
		this.attribute10 = attribute10;
	}
	
	public boolean isHdnVehicleReplacementCover() {
		return hdnVehicleReplacementCover;
	}

	public void setHdnVehicleReplacementCover(boolean hdnVehicleReplacementCover) {
		this.hdnVehicleReplacementCover = hdnVehicleReplacementCover;
	}

	public String getVehicleReplacementCover() {
		return vehicleReplacementCover;
	}

	public void setVehicleReplacementCover(String vehicleReplacementCover) {
		this.vehicleReplacementCover = vehicleReplacementCover;
	}

	public String getFullInvoicePrice() {
		return fullInvoicePrice;
	}

	public void setFullInvoicePrice(String fullInvoicePrice) {
		this.fullInvoicePrice = fullInvoicePrice;
	}

	public String getFullInvoicePriceRoadtax() {
		return fullInvoicePriceRoadtax;
	}

	public void setFullInvoicePriceRoadtax(String fullInvoicePriceRoadtax) {
		this.fullInvoicePriceRoadtax = fullInvoicePriceRoadtax;
	}

	public String getFullInvoicePriceRegCharges() {
		return fullInvoicePriceRegCharges;
	}

	public void setFullInvoicePriceRegCharges(String fullInvoicePriceRegCharges) {
		this.fullInvoicePriceRegCharges = fullInvoicePriceRegCharges;
	}

	public String getFullInvoicePriceInsuranceCost() {
		return fullInvoicePriceInsuranceCost;
	}

	public void setFullInvoicePriceInsuranceCost(String fullInvoicePriceInsuranceCost) {
		this.fullInvoicePriceInsuranceCost = fullInvoicePriceInsuranceCost;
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
	
	/**
	 * @return the nilDepVIR
	 */
	public String getNilDepVIR() {
		return nilDepVIR;
	}

	/**
	 * @param nilDepVIR the nilDepVIR to set
	 */
	public void setNilDepVIR(String nilDepVIR) {
		this.nilDepVIR = nilDepVIR;
	}

	/**
	 * @return the engineProtectorVIR
	 */
	public String getEngineProtectorVIR() {
		return engineProtectorVIR;
	}

	/**
	 * @param engineProtectorVIR the engineProtectorVIR to set
	 */
	public void setEngineProtectorVIR(String engineProtectorVIR) {
		this.engineProtectorVIR = engineProtectorVIR;
	}
	
	public String getFastTagId() {
		return fastTagId;
	}

	public void setFastTagId(String fastTagId) {
		this.fastTagId = fastTagId;
	}
	
	

	public boolean isHdnRoadSideAssistanceCover() {
		return hdnRoadSideAssistanceCover;
	}

	public void setHdnRoadSideAssistanceCover(boolean hdnRoadSideAssistanceCover) {
		this.hdnRoadSideAssistanceCover = hdnRoadSideAssistanceCover;
	}

	public String getRoadSideAssistanceCover() {
		return roadSideAssistanceCover;
	}

	public void setRoadSideAssistanceCover(String roadSideAssistanceCover) {
		this.roadSideAssistanceCover = roadSideAssistanceCover;
	}

	public String getRoadSideAssistancePlan1() {
		return roadSideAssistancePlan1;
	}

	public void setRoadSideAssistancePlan1(String roadSideAssistancePlan1) {
		this.roadSideAssistancePlan1 = roadSideAssistancePlan1;
	}

	public String getRoadSideAssistancePlan2() {
		return roadSideAssistancePlan2;
	}

	public void setRoadSideAssistancePlan2(String roadSideAssistancePlan2) {
		this.roadSideAssistancePlan2 = roadSideAssistancePlan2;
	}
	
	public String getIdvExpe() {
		return idvExpe;
	}

	public void setIdvExpe(String idvExpe) {
		this.idvExpe = idvExpe;
	}

	public String getIsValidDrivingLicenseAvailable() {
		return isValidDrivingLicenseAvailable;
	}
	public void setIsValidDrivingLicenseAvailable(String isValidDrivingLicenseAvailable) {
		this.isValidDrivingLicenseAvailable = isValidDrivingLicenseAvailable;
	}
	
	public String getDirectableDiscount() {
		return directableDiscount;
	}

	public void setDirectableDiscount(String directableDiscount) {
		this.directableDiscount = directableDiscount;
	}
	
	public String getOwnerSerialNumber() {
		return ownerSerialNumber;
	}

	public void setOwnerSerialNumber(String ownerSerialNumber) {
		this.ownerSerialNumber = ownerSerialNumber;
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
	
	public PayAsYouDrive getPayasYouDrive() {
		return payasYouDrive;
	}

	public void setPayasYouDrive(PayAsYouDrive payasYouDrive) {
		this.payasYouDrive = payasYouDrive;
	}
	
	public double getAddlDiscount() {
		return addlDiscount;
	}

	public void setAddlDiscount(double addlDiscount) {
		this.addlDiscount = addlDiscount;
	}

	/**
	 * @return the hybridElectricCarShield
	 */
	public String getHybridElectricCarShield() {
		return hybridElectricCarShield;
	}

	/**
	 * @param hybridElectricCarShield the hybridElectricCarShield to set
	 */
	public void setHybridElectricCarShield(String hybridElectricCarShield) {
		this.hybridElectricCarShield = hybridElectricCarShield;
	}

	/**
	 * @return the hybridElectricCarWithoutDeductible
	 */
	public String getHybridElectricCarWithoutDeductible() {
		return hybridElectricCarWithoutDeductible;
	}

	/**
	 * @param hybridElectricCarWithoutDeductible the hybridElectricCarWithoutDeductible to set
	 */
	public void setHybridElectricCarWithoutDeductible(String hybridElectricCarWithoutDeductible) {
		this.hybridElectricCarWithoutDeductible = hybridElectricCarWithoutDeductible;
	}

	/**
	 * @return the hybridElectricCarWithDeductible1500
	 */
	public String getHybridElectricCarWithDeductible1500() {
		return hybridElectricCarWithDeductible1500;
	}

	/**
	 * @param hybridElectricCarWithDeductible1500 the hybridElectricCarWithDeductible1500 to set
	 */
	public void setHybridElectricCarWithDeductible1500(String hybridElectricCarWithDeductible1500) {
		this.hybridElectricCarWithDeductible1500 = hybridElectricCarWithDeductible1500;
	}

	/**
	 * @return the hybridElectricCarWithDeductible6500
	 */
	public String getHybridElectricCarWithDeductible6500() {
		return hybridElectricCarWithDeductible6500;
	}

	/**
	 * @param hybridElectricCarWithDeductible6500 the hybridElectricCarWithDeductible6500 to set
	 */
	public void setHybridElectricCarWithDeductible6500(String hybridElectricCarWithDeductible6500) {
		this.hybridElectricCarWithDeductible6500 = hybridElectricCarWithDeductible6500;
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

	public String getNoOfDrivers() {
		return noOfDrivers;
	}

	public void setNoOfDrivers(String noOfDrivers) {
		this.noOfDrivers = noOfDrivers;
	}

	public String getRoadSideAssistancePlan3() {
		return roadSideAssistancePlan3;
	}

	public void setRoadSideAssistancePlan3(String roadSideAssistancePlan3) {
		this.roadSideAssistancePlan3 = roadSideAssistancePlan3;
	}

	public String getRoadSideAssistancePlan4() {
		return roadSideAssistancePlan4;
	}

	public void setRoadSideAssistancePlan4(String roadSideAssistancePlan4) {
		this.roadSideAssistancePlan4 = roadSideAssistancePlan4;
	}

	public String getRoadSideAssistancePlan5() {
		return roadSideAssistancePlan5;
	}

	public void setRoadSideAssistancePlan5(String roadSideAssistancePlan5) {
		this.roadSideAssistancePlan5 = roadSideAssistancePlan5;
	}

	public String getRoadSideAssistancePlan7() {
		return roadSideAssistancePlan7;
	}

	public void setRoadSideAssistancePlan7(String roadSideAssistancePlan7) {
		this.roadSideAssistancePlan7 = roadSideAssistancePlan7;
	}

	public String getRoadSideAssistancePlan8() {
		return roadSideAssistancePlan8;
	}

	public void setRoadSideAssistancePlan8(String roadSideAssistancePlan8) {
		this.roadSideAssistancePlan8 = roadSideAssistancePlan8;
	}

	public String getEvProtection() {
		return evProtection;
	}

	public void setEvProtection(String evProtection) {
		this.evProtection = evProtection;
	}

	public String getEvProtectionPlan1() {
		return evProtectionPlan1;
	}

	public void setEvProtectionPlan1(String evProtectionPlan1) {
		this.evProtectionPlan1 = evProtectionPlan1;
	}

	public String getEvProtectionPlan2() {
		return evProtectionPlan2;
	}

	public void setEvProtectionPlan2(String evProtectionPlan2) {
		this.evProtectionPlan2 = evProtectionPlan2;
	}

	public boolean isHdnEmergencyMedical() {
		return hdnEmergencyMedical;
	}

	public String getEmergencyMedical() {
		return emergencyMedical;
	}

	public String getEmergencyMedicalLimit() {
		return emergencyMedicalLimit;
	}

	public void setHdnEmergencyMedical(boolean hdnEmergencyMedical) {
		this.hdnEmergencyMedical = hdnEmergencyMedical;
	}

	public void setEmergencyMedical(String emergencyMedical) {
		this.emergencyMedical = emergencyMedical;
	}

	public void setEmergencyMedicalLimit(String emergencyMedicalLimit) {
		this.emergencyMedicalLimit = emergencyMedicalLimit;
	}

	@Override
	public DiffResult diff(VehicleDetails obj) {
		return new DiffBuilder(this, obj, ToStringStyle.SHORT_PREFIX_STYLE)
				.append("ProductName", this.ProductName, obj.ProductName)
				.append("accidentcoverforpaiddriver", this.accidentcoverforpaiddriver, obj.accidentcoverforpaiddriver)
				.append("automobileAssociationMembership", this.automobileAssociationMembership,
						obj.automobileAssociationMembership)
				//.append("campaignDiscount", this.campaignDiscount, obj.campaignDiscount)
				.append("carRegisteredCity", this.carRegisteredCity, obj.carRegisteredCity)
				.append("claimsMadeInPreviousPolicy", this.claimsMadeInPreviousPolicy, obj.claimsMadeInPreviousPolicy)
				.append("depreciationWaiver", this.depreciationWaiver, obj.depreciationWaiver)
				.append("engineCapacityAmount", this.engineCapacityAmount, obj.engineCapacityAmount)
				.append("engineprotector", this.engineprotector, obj.engineprotector)
				.append("fibreglass", this.fibreglass, obj.fibreglass)
				.append("hdnDepreciation", this.hdnDepreciation, obj.hdnDepreciation)
				.append("hdnInvoicePrice", this.hdnInvoicePrice, obj.hdnInvoicePrice)
				.append("hdnKeyReplacement", this.hdnKeyReplacement, obj.hdnKeyReplacement)
				.append("hdnLossOfBaggage", this.hdnLossOfBaggage, obj.hdnLossOfBaggage)
				.append("hdnNCBProtector", this.hdnNCBProtector, obj.hdnNCBProtector)
				.append("hdnProtector", this.hdnProtector, obj.hdnProtector)
				.append("hdnRoadTax", this.hdnRoadTax, obj.hdnRoadTax)
				.append("hdnSpareCar", this.hdnSpareCar, obj.hdnSpareCar)
				.append("hdnTyreCover", this.hdnTyreCover, obj.hdnTyreCover)
				.append("hdnWindShield", this.hdnWindShield, obj.hdnWindShield)
				.append("invoicePrice", this.invoicePrice, obj.invoicePrice)
				.append("isBiFuelKit", this.isBiFuelKit, obj.isBiFuelKit)
				.append("isBiFuelKitYes", this.isBiFuelKitYes, obj.isBiFuelKitYes)
				.append("addonValue", this.addonValue, obj.addonValue)
				.append("isCarOwnershipChanged", this.isCarOwnershipChanged, obj.isCarOwnershipChanged)
				.append("keyreplacement", this.keyreplacement, obj.keyreplacement)
				.append("legalliabilitytopaiddriver", this.legalliabilitytopaiddriver, obj.legalliabilitytopaiddriver)
				.append("legalliabilitytoemployees", this.legalliabilitytoemployees, obj.legalliabilitytoemployees)
				.append("lossOfBaggage", this.lossOfBaggage, obj.lossOfBaggage)
				.append("valueOfLossOfBaggage", this.valueOfLossOfBaggage, obj.valueOfLossOfBaggage)
				.append("modified_idv_value", this.modified_idv_value, obj.modified_idv_value)
				.append("modify_your_idv", this.modify_your_idv, obj.modify_your_idv)
				.append("ncbprotector", this.ncbprotector, obj.ncbprotector)
				.append("noClaimBonusPercent", this.noClaimBonusPercent, obj.noClaimBonusPercent)
				.append("original_idv", this.original_idv, obj.original_idv)
				.append("personalaccidentcoverforunnamedpassengers", this.personalaccidentcoverforunnamedpassengers,
						obj.personalaccidentcoverforunnamedpassengers)
				.append("spareCar", this.spareCar, obj.spareCar)
				.append("spareCarLimit", this.spareCarLimit, obj.spareCarLimit)
				.append("technicalDiscount", this.technicalDiscount, obj.technicalDiscount)
				.append("towingChargesCover", this.towingChargesCover, obj.towingChargesCover)
				.append("towingChargesCover_SI", this.towingChargesCover_SI, obj.towingChargesCover_SI)
				.append("typeOfCover", this.typeOfCover, obj.typeOfCover)
				.append("tyreCover", this.tyreCover, obj.tyreCover)
				.append("vehicleManufacturerName", this.vehicleManufacturerName, obj.vehicleManufacturerName)
				.append("vehicleModelCode", this.vehicleModelCode, obj.vehicleModelCode)
				.append("vehicleSubLine", this.vehicleSubLine, obj.vehicleSubLine)
				.append("vehicleregDate", this.vehicleregDate, obj.vehicleregDate)
				.append("voluntarydeductible", this.voluntarydeductible, obj.voluntarydeductible)
				.append("windShieldGlass", this.windShieldGlass, obj.windShieldGlass)
				.append("yearOfManufacture", this.yearOfManufacture, obj.yearOfManufacture)
				.append("previousPolicyExpiryDate", this.previousPolicyExpiryDate, obj.previousPolicyExpiryDate)
				.append("previousPolicyType", this.previousPolicyType, obj.previousPolicyType)
				.append("cpaCoverisRequired", this.cpaCoverisRequired, obj.cpaCoverisRequired)
				.append("cover_elec_acc",this.cover_elec_acc, obj.cover_elec_acc)
				.append("cover_elec_acc",this.cover_non_elec_acc, obj.cover_non_elec_acc)
				.append("cpaSumInsured", this.cpaSumInsured, obj.cpaSumInsured)	
				.append("isBundleDiscountApply", this.isBundleDiscountApply, obj.isBundleDiscountApply)			
				.append("tppdLimit", this.tppdLimit, obj.tppdLimit)
				.append("region", this.region, obj.region)
				.append("hdnVehicleReplacementCover", this.hdnVehicleReplacementCover, obj.hdnVehicleReplacementCover)
				.append("vehicleReplacementCover", this.vehicleReplacementCover, obj.vehicleReplacementCover)
				.append("bunkCode", this.bunkCode, obj.bunkCode)
				.append("engineProtectorVIR", this.engineProtectorVIR, obj.engineProtectorVIR)
				.append("nilDepVIR", this.nilDepVIR, obj.nilDepVIR)
				.append("hdnEmergencyMedical", this.hdnEmergencyMedical, obj.hdnEmergencyMedical)
				.append("emergencyMedical", this.emergencyMedical, obj.emergencyMedical)
				.append("emergencyMedicalLimit", this.emergencyMedicalLimit, obj.emergencyMedicalLimit)
				.build();
	}
	
}
