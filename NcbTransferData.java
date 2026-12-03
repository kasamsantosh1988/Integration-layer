package com.xerago.rsa.dto.goodsandpassengercaryying.request;

import io.swagger.annotations.ApiModelProperty;

public class NcbTransferData {

	@ApiModelProperty(required = false, value = "NCB Transfer Certificate")
	private byte[] ncbTransferCertificate;

	@ApiModelProperty(required = false, value = "NCB Transfer Certificate File Name")
	private String ncbTransferFileName;

	@ApiModelProperty(required = false, value = ".PDF,.JPEG,.DOC,DOCX,.PNG")
	private String ncbTransferFileFormat;

	public byte[] getNcbTransferCertificate() {
		return ncbTransferCertificate;
	}

	public void setNcbTransferCertificate(byte[] ncbTransferCertificate) {
		this.ncbTransferCertificate = ncbTransferCertificate;
	}

	public String getNcbTransferFileName() {
		return ncbTransferFileName;
	}

	public void setNcbTransferFileName(String ncbTransferFileName) {
		this.ncbTransferFileName = ncbTransferFileName;
	}

	public String getNcbTransferFileFormat() {
		return ncbTransferFileFormat;
	}

	public void setNcbTransferFileFormat(String ncbTransferFileFormat) {
		this.ncbTransferFileFormat = ncbTransferFileFormat;
	}

}