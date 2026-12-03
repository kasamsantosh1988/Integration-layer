package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

public class Trailers {

	@JacksonXmlElementWrapper(useWrapping = false)
	private List<TrailerDetails> trailerDetails;

	public List<TrailerDetails> getTrailerDetails() {
		return trailerDetails;
	}

	public void setTrailerDetails(List<TrailerDetails> trailerDetails) {
		this.trailerDetails = trailerDetails;
	}

}
