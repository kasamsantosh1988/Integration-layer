package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class ElectricalAccessoriesDetails {
	
	@ApiModelProperty(value = "Name Of Electronic Accessories", required = false, example = "battery")
	private String NameOfElectronicAccessories;
	
	@ApiModelProperty(value = "Make Model of Electric Accessories", required = false, example = "AMARAN")
	private String MakeModel;

	@ApiModelProperty(value = "Value of Electric Accessories", required = false, example = "2000")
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
