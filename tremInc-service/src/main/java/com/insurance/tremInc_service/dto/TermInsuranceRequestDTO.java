package com.insurance.tremInc_service.dto;

public class TermInsuranceRequestDTO {

	private TermInsurancePersonalDetailsDTO personalDetails;
	private TermInsuranceLocationDetailsDTO locationDetails;
	private TermInsuranceAdditionalDetailsDTO additionalDetails;

	public TermInsurancePersonalDetailsDTO getPersonalDetails() {
		return personalDetails;
	}

	public void setPersonalDetails(TermInsurancePersonalDetailsDTO personalDetails) {
		this.personalDetails = personalDetails;
	}

	public TermInsuranceLocationDetailsDTO getLocationDetails() {
		return locationDetails;
	}

	public void setLocationDetails(TermInsuranceLocationDetailsDTO locationDetails) {
		this.locationDetails = locationDetails;
	}

	public TermInsuranceAdditionalDetailsDTO getAdditionalDetails() {
		return additionalDetails;
	}

	public void setAdditionalDetails(TermInsuranceAdditionalDetailsDTO additionalDetails) {
		this.additionalDetails = additionalDetails;
	}

}
