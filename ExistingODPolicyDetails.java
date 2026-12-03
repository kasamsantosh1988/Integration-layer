package com.xerago.rsa.dto.privatecar.request;

import io.swagger.annotations.ApiModelProperty;

public class ExistingODPolicyDetails {

	@ApiModelProperty(name = "Existing Own Damage Policy Insurer Name.", required = false, example = "National Insurance Co. Ltd.")
	private String odInsurer;

	@ApiModelProperty(name = "Existing Own Damage policy number.", required = false, example = "RTGRT4523fTRF")
	private String odPolicyNumber;

	@ApiModelProperty(name = "Existing Own Damage policy start date.", required = false, example = "13/07/2018")
	private String odInceptionDate;

	@ApiModelProperty(name = "Existing Own Damage policy Expiry Date.", required = false, example = "12/07/2020")
	private String odExpiryDate;

	@ApiModelProperty(name = "Own Damage policy term", required = false, example = "1")
	private int odPolicyTerm;

	@ApiModelProperty(name = "Address 1", required = true, example = "RGfbfg street")
	private String odAddress1;

	@ApiModelProperty(name = "Address 2", required = false, example = "RTG street")
	private String odAddress2;

	@ApiModelProperty(name = "city name", required = true, example = "CHENNAI")
	private String odCity;

	@ApiModelProperty(name = "pincode", required = true, example = "600096")
	private String odPincode;

	public ExistingODPolicyDetails() {

	}

	/**
	 * @return the odInsurer
	 */
	public String getOdInsurer() {
		return odInsurer;
	}

	/**
	 * @param odInsurer
	 *            the odInsurer to set
	 */
	public void setOdInsurer(String odInsurer) {
		this.odInsurer = odInsurer;
	}

	/**
	 * @return the odPolicyNumber
	 */
	public String getOdPolicyNumber() {
		return odPolicyNumber;
	}

	/**
	 * @param odPolicyNumber
	 *            the odPolicyNumber to set
	 */
	public void setOdPolicyNumber(String odPolicyNumber) {
		this.odPolicyNumber = odPolicyNumber;
	}

	/**
	 * @return the odInceptionDate
	 */
	public String getOdInceptionDate() {
		return odInceptionDate;
	}

	/**
	 * @param odInceptionDate
	 *            the odInceptionDate to set
	 */
	public void setOdInceptionDate(String odInceptionDate) {
		this.odInceptionDate = odInceptionDate;
	}

	/**
	 * @return the odExpiryDate
	 */
	public String getOdExpiryDate() {
		return odExpiryDate;
	}

	/**
	 * @param odExpiryDate
	 *            the odExpiryDate to set
	 */
	public void setOdExpiryDate(String odExpiryDate) {
		this.odExpiryDate = odExpiryDate;
	}

	/**
	 * @return the odPolicyTerm
	 */
	public int getOdPolicyTerm() {
		return odPolicyTerm;
	}

	/**
	 * @param odPolicyTerm
	 *            the odPolicyTerm to set
	 */
	public void setOdPolicyTerm(int odPolicyTerm) {
		this.odPolicyTerm = odPolicyTerm;
	}

	/**
	 * @return the odAddress1
	 */
	public String getOdAddress1() {
		return odAddress1;
	}

	/**
	 * @param odAddress1
	 *            the odAddress1 to set
	 */
	public void setOdAddress1(String odAddress1) {
		this.odAddress1 = odAddress1;
	}

	/**
	 * @return the odAddress2
	 */
	public String getOdAddress2() {
		return odAddress2;
	}

	/**
	 * @param odAddress2
	 *            the odAddress2 to set
	 */
	public void setOdAddress2(String odAddress2) {
		this.odAddress2 = odAddress2;
	}

	/**
	 * @return the odCity
	 */
	public String getOdCity() {
		return odCity;
	}

	/**
	 * @param odCity
	 *            the odCity to set
	 */
	public void setOdCity(String odCity) {
		this.odCity = odCity;
	}

	/**
	 * @return the odPincode
	 */
	public String getOdPincode() {
		return odPincode;
	}

	/**
	 * @param odPincode
	 *            the odPincode to set
	 */
	public void setOdPincode(String odPincode) {
		this.odPincode = odPincode;
	}

}
