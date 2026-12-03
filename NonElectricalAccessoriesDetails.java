package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class NonElectricalAccessoriesDetails {
	
	@ApiModelProperty(value = "Name Of Non-Electronic Accessories", required = true, example = "tyre")
	private String NameOfElectronicAccessories;
	
	@ApiModelProperty(value = "Make Model of Non-Electric Accessories", required = true, example = "MRF")
	private String MakeModel;
	
	@ApiModelProperty(value = "Value of Non-Electric Accessories", required = true, example = "2000")
	private long Value;
	
	public String getNameOfElectronicAccessories() {
		return NameOfElectronicAccessories;
	}
	public void setNameOfElectronicAccessories(String nameOfElectronicAccessories) {
		NameOfElectronicAccessories = nameOfElectronicAccessories;
	}
	
	public String getMakeModel() {
		return MakeModel;
	}
	public void setMakeModel(String makeModel) {
		MakeModel = makeModel;
	}
	
	public long getValue() {
		return Value;
	}
	public void setValue(long value) {
		Value = value;
	}
	
}
