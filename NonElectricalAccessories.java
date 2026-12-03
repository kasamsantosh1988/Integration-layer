package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;


public class NonElectricalAccessories {
	
	@JacksonXmlElementWrapper(useWrapping=false)
	private List<NonElectricalAccessoriesDetails> nonelectronicAccessoriesDetails;

	public List<NonElectricalAccessoriesDetails> getNonelectronicAccessoriesDetails() {
		return nonelectronicAccessoriesDetails;
	}

	public void setNonelectronicAccessoriesDetails(List<NonElectricalAccessoriesDetails> nonelectronicAccessoriesDetails) {
		this.nonelectronicAccessoriesDetails = nonelectronicAccessoriesDetails;
	}

}
