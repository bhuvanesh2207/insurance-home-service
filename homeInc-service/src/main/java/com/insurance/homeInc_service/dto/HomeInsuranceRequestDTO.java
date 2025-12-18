package com.insurance.homeInc_service.dto;

public class HomeInsuranceRequestDTO {

	private HomeInsuranceCoverageDetailsDTO coverageDetails;
	private HomeInsuranceOwnerDetailsDTO ownerDetails;
	private HomeInsurancePropertyDetailsDTO propertyDetails;

	public HomeInsuranceCoverageDetailsDTO getCoverageDetails() {
		return coverageDetails;
	}

	public void setCoverageDetails(HomeInsuranceCoverageDetailsDTO coverageDetails) {
		this.coverageDetails = coverageDetails;
	}

	public HomeInsuranceOwnerDetailsDTO getOwnerDetails() {
		return ownerDetails;
	}

	public void setOwnerDetails(HomeInsuranceOwnerDetailsDTO ownerDetails) {
		this.ownerDetails = ownerDetails;
	}

	public HomeInsurancePropertyDetailsDTO getPropertyDetails() {
		return propertyDetails;
	}

	public void setPropertyDetails(HomeInsurancePropertyDetailsDTO propertyDetails) {
		this.propertyDetails = propertyDetails;
	}

}
