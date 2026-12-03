package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

public class ElectricalAccessories {
	
	@JacksonXmlElementWrapper(useWrapping=false)
	private List<ElectricalAccessoriesDetails> electronicAccessoriesDetails;

	public List<ElectricalAccessoriesDetails> getElectronicAccessoriesDetails() {
		return electronicAccessoriesDetails;
	}

	public void setElectronicAccessoriesDetails(List<ElectricalAccessoriesDetails> electronicAccessoriesDetails) {
		this.electronicAccessoriesDetails = electronicAccessoriesDetails;
	}

}
