package com.xerago.rsa.dto.privatecar.response;

import com.xerago.rsa.dto.privatecar.request.CalculatePremiumRequest;

import io.swagger.annotations.ApiModelProperty;

public class FetchQuoteResponse 
{
	@ApiModelProperty(value = "calculatePremiumRequest")
	private CalculatePremiumRequest calculatePremiumRequest;
	
	@ApiModelProperty(value = "premiumDetails")
	private PremiumDetails premiumDetails;
	
	@ApiModelProperty(value = "otpVerified")
	private String otpVerified;

	@ApiModelProperty(value = "errorMessage")
    private String errorMessage;
	
	@ApiModelProperty(value = "renderPage")
    private String renderPage;

	public CalculatePremiumRequest getCalculatePremiumRequest() {
		return calculatePremiumRequest;
	}

	public void setCalculatePremiumRequest(CalculatePremiumRequest calculatePremiumRequest) {
		this.calculatePremiumRequest = calculatePremiumRequest;
	}

	public PremiumDetails getPremiumDetails() {
		return premiumDetails;
	}

	public void setPremiumDetails(PremiumDetails premiumDetails) {
		this.premiumDetails = premiumDetails;
	}

	public String getOtpVerified() {
		return otpVerified;
	}

	public void setOtpVerified(String otpVerified) {
		this.otpVerified = otpVerified;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getRenderPage() {
		return renderPage;
	}

	public void setRenderPage(String renderPage) {
		this.renderPage = renderPage;
	}
	
	
}
