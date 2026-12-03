package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "ProposerDetails", description = "TODO")
public class ProposerDetails {

	// Personal Information Section

	@ApiModelProperty(value = "Proposer Title", allowableValues = "Mr., Ms., Mrs.", required = true, example = "Mr.")
	private String title;
	
	@ApiModelProperty(value = "Proposer FirstName", required = true, example = "dharane")
	private String firstName;
	
	@ApiModelProperty(value = "Proposer LastName", required = true, example = "R")
	private String lastName;
	
	@ApiModelProperty(value = "Proposer Email", required = true, example = "techteam5@xerago.mail")
	private String emailId;
	
	@ApiModelProperty(value = "Proposer MobileNumber", required = true, example = "9578619959")
	private String mobileNo;
	
	@ApiModelProperty(value = "Proposer statecode", required = false, example = "0444")
	private String stdCode;
	
	@ApiModelProperty(value = "Proposer PhoneNumber", required = false, example = "434252")
	private String phoneNo;
	
	@ApiModelProperty(value = "Proposer Date of Birth", required = true, example = "01/12/1990")
	private String dateOfBirth;
	
	@ApiModelProperty(value = "Proposer Occupation", allowableValues = "Armed Forces, Business / Sales Profession, Central / State Government Employee, Corporate Executive, Engineering Profession, Financial Services Profession, Heads of Government, Heads of State, Home Maker / Housewife, IT Profession, Medical Profession, Musician / Artist, Sports Person, Student, Teaching Profession, Political Party Official, Politician, Senior Government Official, Senior Judicial Official, Senior Military Official, State-owned Corporation Official, Others", required = true, example = "Politician")
	private String occupation;
	
	// Nomination for PA Section
	@ApiModelProperty(value = "Proposer Nominee Name", required = false, example = "eyes")
	private String nomineeName;
	
	@ApiModelProperty(value = "Proposer Nominee Age", required = false, example = "17")
	private String nomineeAge;
	
	@ApiModelProperty(value = "Proposer Relationship with Nominee", required = false, allowableValues = "Spouse, Father, Mother, Son, Daughter, Brother, Sister, Grand Son, Grand Daughter, Grand Father, Grand Mother, Father-in-Law, Mother-in-Law, Son-in-Law, Brother-in-Law, Daughter-in-Law, Sister-in-Law, Uncle, Aunt, Cousin, Nephew, Niece, Legal Guardian", example = "Uncle")
	private String relationshipWithNominee;
	
	@ApiModelProperty(value = "Proposer Nominee's Guardian Name", required = true, example = "fvjdfvbdn")
	private String guardianName;
	
	@ApiModelProperty(value = "Proposer Nominee's Guardian Age", required = true, example = "45")
	private String guardianAge;
	
	@ApiModelProperty(value = "Proposer Nominee's Relationship with Guardian Name", allowableValues = "Spouse, Father, Mother, Son, Daughter, Brother, Sister, Grand Son, Grand Daughter, Grand Father, Grand Mother, Father-in-Law, Mother-in-Law, Son-in-Law, Brother-in-Law, Daughter-in-Law, Sister-in-Law, Uncle, Aunt, Cousin, Nephew, Niece, Legal Guardian", required = true, example = "Cousin")
	private String relationshipwithGuardian;

	// Contact Address Section
	@ApiModelProperty(value = "Proposer Contact Address1", required = false, example = "Address1")
	private String contactAddress1;
	
	@ApiModelProperty(value = "Proposer Contact Address2", required = false, example = "Address2")
	private String contactAddress2;
	
	@ApiModelProperty(value = "Proposer Contact Address3", required = false, example = "Address3")
	private String contactAddress3;
	
	@ApiModelProperty(value = "Proposer Contact Address4", required = false, example = "Address4")
	private String contactAddress4;
	
	@ApiModelProperty(value = "Proposer Contact City", required = false, example = "CHENNAI")
	private String contactCity;
	
	@ApiModelProperty(value = "Proposer Contact PINCODE", required = false, example = "600018")
	private String contactPinCode;
	
	@ApiModelProperty(value = "Proposer Contact STATE", required = false, example = "Tamilnadu")
	private String contactState;
	
	@ApiModelProperty(value = "Proposer Aadhar Number. Not Required While Get Quote", required = false, example = "987456321012")
	private String aadharNumber;
	
	@ApiModelProperty(value = "Proposer Pan Number. Not Required While Get Quote", required = false, example = "EAVPS1254J")
	private String panNumber;
	
	@JsonProperty("GSTIN")
	private String gstin;
	
	@ApiModelProperty(value ="EIA number. Not Required",required=false,example="EIA251205")
	private String eiaNumber;
	
	@ApiModelProperty(value ="IR name. Not Required",required= false,example="NSDL Database Management Limited")
	private String irName;
	
	private String updatePanAaadharLater;
	
	@ApiModelProperty(required= false, example = "YES")
	private String validatePan;
	
	@ApiModelProperty(required= false, value = "PAN or Form60 or Form49a should be uploaded")
	private byte[] uploadForm;
	
	@ApiModelProperty(required= false, value = "fileName of the pan uploaded")
	private String fileName;
	
	@ApiModelProperty(required= false, example = "YES")
	private String kycDone;
	
	@ApiModelProperty(required= false, example = "KYC00001")
	private String uniqueId;
	
	@ApiModelProperty(required= false)
	private String cKycNumber;
	
	@ApiModelProperty(required= false, value = ".PDF,.JPEG,.DOC,DOCX,.PNG")
	private String fileFormat;

	@ApiModelProperty(required= false, example = "Tamilnadu")
	private String insuredState;

	@ApiModelProperty(required= false, example = "Tamilnadu")
	private String insurerState;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getNomineeName() {
		return nomineeName;
	}

	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}

	public String getNomineeAge() {
		return nomineeAge;
	}

	public void setNomineeAge(String nomineeAge) {
		this.nomineeAge = nomineeAge;
	}

	public String getRelationshipWithNominee() {
		return relationshipWithNominee;
	}

	public void setRelationshipWithNominee(String relationshipWithNominee) {
		this.relationshipWithNominee = relationshipWithNominee;
	}

	public String getGuardianName() {
		return guardianName;
	}

	public void setGuardianName(String guardianName) {
		this.guardianName = guardianName;
	}

	public String getGuardianAge() {
		return guardianAge;
	}

	public void setGuardianAge(String guardianAge) {
		this.guardianAge = guardianAge;
	}

	public String getRelationshipwithGuardian() {
		return relationshipwithGuardian;
	}

	public void setRelationshipwithGuardian(String relationshipwithGuardian) {
		this.relationshipwithGuardian = relationshipwithGuardian;
	}

	public String getContactAddress1() {
		return contactAddress1;
	}

	public void setContactAddress1(String contactAddress1) {
		this.contactAddress1 = contactAddress1;
	}

	public String getContactAddress2() {
		return contactAddress2;
	}

	public void setContactAddress2(String contactAddress2) {
		this.contactAddress2 = contactAddress2;
	}

	public String getContactAddress3() {
		return contactAddress3;
	}

	public void setContactAddress3(String contactAddress3) {
		this.contactAddress3 = contactAddress3;
	}

	public String getContactAddress4() {
		return contactAddress4;
	}

	public void setContactAddress4(String contactAddress4) {
		this.contactAddress4 = contactAddress4;
	}

	public String getContactCity() {
		return contactCity;
	}

	public void setContactCity(String contactCity) {
		this.contactCity = contactCity;
	}

	public String getContactPinCode() {
		return contactPinCode;
	}

	public void setContactPinCode(String contactPinCode) {
		this.contactPinCode = contactPinCode;
	}

	public String getContactState() {
		return contactState;
	}

	public void setContactState(String contactState) {
		this.contactState = contactState;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getStdCode() {
		return stdCode;
	}

	public void setStdCode(String stdCode) {
		this.stdCode = stdCode;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getGstin() {
		return gstin;
	}

	public void setGstin(String gstin) {
		this.gstin = gstin;
	}

        public String getEiaNumber() {
		return eiaNumber;
	}

	public void setEiaNumber(String eiaNumber) {
		this.eiaNumber = eiaNumber;
	}

	public String getIrName() {
		return irName;
	}

	public void setIrName(String irName) {
		this.irName = irName;
	}
	
	public String getValidatePan() {
		return validatePan;
	}

	public void setValidatePan(String validatePan) {
		this.validatePan = validatePan;
	}

	public byte[] getUploadForm() {
		return uploadForm;
	}

	public void setUploadForm(byte[] uploadForm) {
		this.uploadForm = uploadForm;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	public String getKycDone() {
		return kycDone;
	}

	public void setKycDone(String kycDone) {
		this.kycDone = kycDone;
	}

	public String getUniqueId() {
		return uniqueId;
	}

	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}

	public String getcKycNumber() {
		return cKycNumber;
	}

	public void setcKycNumber(String cKycNumber) {
		this.cKycNumber = cKycNumber;
	}

	public String getFileFormat() {
		return fileFormat;
	}

	public void setFileFormat(String fileFormat) {
		this.fileFormat = fileFormat;
	}

	public String getInsuredState() {
		return insuredState;
	}

	public void setInsuredState(String insuredState) {
		this.insuredState = insuredState;
	}

	public String getInsurerState() {
		return insurerState;
	}

	public void setInsurerState(String insurerState) {
		this.insurerState = insurerState;
	}

}
