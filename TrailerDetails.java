package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class TrailerDetails {

	@ApiModelProperty(value = "Make of Trailer", required = true, example = "")
	private String trailerMake;

	@ApiModelProperty(value = "Model of Trailer", required = true, example = "")
	private String trailerModel;

	@ApiModelProperty(value = "IDV of Trailer", required = true, example = "")
	private String trailerIdv;

	@ApiModelProperty(value = "Year Of Manufacture of Trailer", required = true, example = "")
	private String trailerYearOfManufacture;

	@ApiModelProperty(value = "Chassis Number of Trailer", required = true, example = "")
	private String trailerChassisNo;

	@ApiModelProperty(value = "Registration Number of Trailer", required = true, example = "")
	private String trailerRegistrationNo;

	public String getTrailerMake() {
		return trailerMake;
	}

	public void setTrailerMake(String trailerMake) {
		this.trailerMake = trailerMake;
	}

	public String getTrailerModel() {
		return trailerModel;
	}

	public void setTrailerModel(String trailerModel) {
		this.trailerModel = trailerModel;
	}

	public String getTrailerIdv() {
		return trailerIdv;
	}

	public void setTrailerIdv(String trailerIdv) {
		this.trailerIdv = trailerIdv;
	}

	public String getTrailerYearOfManufacture() {
		return trailerYearOfManufacture;
	}

	public void setTrailerYearOfManufacture(String trailerYearOfManufacture) {
		this.trailerYearOfManufacture = trailerYearOfManufacture;
	}

	public String getTrailerChassisNo() {
		return trailerChassisNo;
	}

	public void setTrailerChassisNo(String trailerChassisNo) {
		this.trailerChassisNo = trailerChassisNo;
	}

	public String getTrailerRegistrationNo() {
		return trailerRegistrationNo;
	}

	public void setTrailerRegistrationNo(String trailerRegistrationNo) {
		this.trailerRegistrationNo = trailerRegistrationNo;
	}

}