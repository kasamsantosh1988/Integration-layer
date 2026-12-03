package com.xerago.rsa.dto.privatecar.request;

import io.swagger.annotations.ApiModelProperty;

public class PayAsYouDrive {
	
		@ApiModelProperty(value = "Possible values are true/false", required = true, example = "false")
		private boolean hdnPayAsYouDrive; 
		
		@ApiModelProperty(required= false, value = "Possible values greater than 0")
		private String initialOdometerReading;
		
		@ApiModelProperty(required= false, value = "odometer Reading Image should be uploaded")
		private byte[] odometerReadingImage;
		
		@ApiModelProperty(required= false, value = "Vehicle Image with Registration Number should be uploaded")
		private byte[] vehicleImageWithRegNo;
		
		private String odometerReadingImgFileName;
		
		private String vehImageWithRegNoFileName;

		public boolean isHdnPayAsYouDrive() {
			return hdnPayAsYouDrive;
		}

		public void setHdnPayAsYouDrive(boolean hdnPayAsYouDrive) {
			this.hdnPayAsYouDrive = hdnPayAsYouDrive;
		}

		public String getInitialOdometerReading() {
			return initialOdometerReading;
		}

		public void setInitialOdometerReading(String initialOdometerReading) {
			this.initialOdometerReading = initialOdometerReading;
		}

		public byte[] getOdometerReadingImage() {
			return odometerReadingImage;
		}

		public void setOdometerReadingImage(byte[] odometerReadingImage) {
			this.odometerReadingImage = odometerReadingImage;
		}

		public byte[] getVehicleImageWithRegNo() {
			return vehicleImageWithRegNo;
		}

		public void setVehicleImageWithRegNo(byte[] vehicleImageWithRegNo) {
			this.vehicleImageWithRegNo = vehicleImageWithRegNo;
		}

		public String getOdometerReadingImgFileName() {
			return odometerReadingImgFileName;
		}

		public void setOdometerReadingImgFileName(String odometerReadingImgFileName) {
			this.odometerReadingImgFileName = odometerReadingImgFileName;
		}

		public String getVehImageWithRegNoFileName() {
			return vehImageWithRegNoFileName;
		}

		public void setVehImageWithRegNoFileName(String vehImageWithRegNoFileName) {
			this.vehImageWithRegNoFileName = vehImageWithRegNoFileName;
		}
		

}
