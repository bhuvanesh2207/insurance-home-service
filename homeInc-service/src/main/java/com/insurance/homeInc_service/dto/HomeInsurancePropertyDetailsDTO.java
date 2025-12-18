package com.insurance.homeInc_service.dto;

public class HomeInsurancePropertyDetailsDTO {

	private String addressLine1;
	private String addressLine2;
	private String city;
	private String state;
	private String pincode;

	private String propertyType; // Apartment / Independent House / Villa / Other
	private String constructionType; // RCC / Wood / Brick / Other
	private Integer yearOfConstruction;
	private Double propertySizeSqFt; // Optional, for AI to calculate sum insured
	private Integer numberOfFloors; // Optional, risk evaluation
	private Boolean isOccupied; // Owner-occupied or rented

	// Risk flags
	private Boolean floodProneArea;
	private Boolean earthquakeProneArea;
	private Boolean theftProneArea;

	// Security features
	private Boolean hasCCTV;
	private Boolean hasAlarmSystem;
	private Boolean hasFireExtinguisher;

	public Double getPropertySizeSqFt() {
		return propertySizeSqFt;
	}

	public void setPropertySizeSqFt(Double propertySizeSqFt) {
		this.propertySizeSqFt = propertySizeSqFt;
	}

	public Integer getNumberOfFloors() {
		return numberOfFloors;
	}

	public void setNumberOfFloors(Integer numberOfFloors) {
		this.numberOfFloors = numberOfFloors;
	}

	public Boolean getIsOccupied() {
		return isOccupied;
	}

	public void setIsOccupied(Boolean isOccupied) {
		this.isOccupied = isOccupied;
	}

	public Boolean getHasCCTV() {
		return hasCCTV;
	}

	public void setHasCCTV(Boolean hasCCTV) {
		this.hasCCTV = hasCCTV;
	}

	public Boolean getHasAlarmSystem() {
		return hasAlarmSystem;
	}

	public void setHasAlarmSystem(Boolean hasAlarmSystem) {
		this.hasAlarmSystem = hasAlarmSystem;
	}

	public Boolean getHasFireExtinguisher() {
		return hasFireExtinguisher;
	}

	public void setHasFireExtinguisher(Boolean hasFireExtinguisher) {
		this.hasFireExtinguisher = hasFireExtinguisher;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPropertyType() {
		return propertyType;
	}

	public void setPropertyType(String propertyType) {
		this.propertyType = propertyType;
	}

	public String getConstructionType() {
		return constructionType;
	}

	public void setConstructionType(String constructionType) {
		this.constructionType = constructionType;
	}

	public Integer getYearOfConstruction() {
		return yearOfConstruction;
	}

	public void setYearOfConstruction(Integer yearOfConstruction) {
		this.yearOfConstruction = yearOfConstruction;
	}

	public Boolean getFloodProneArea() {
		return floodProneArea;
	}

	public void setFloodProneArea(Boolean floodProneArea) {
		this.floodProneArea = floodProneArea;
	}

	public Boolean getEarthquakeProneArea() {
		return earthquakeProneArea;
	}

	public void setEarthquakeProneArea(Boolean earthquakeProneArea) {
		this.earthquakeProneArea = earthquakeProneArea;
	}

	public Boolean getTheftProneArea() {
		return theftProneArea;
	}

	public void setTheftProneArea(Boolean theftProneArea) {
		this.theftProneArea = theftProneArea;
	}

}
