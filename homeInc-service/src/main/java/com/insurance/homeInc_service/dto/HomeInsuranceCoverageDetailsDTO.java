package com.insurance.homeInc_service.dto;

public class HomeInsuranceCoverageDetailsDTO {

	private Integer sumInsured; // Total coverage amount

	// Core coverage
	private Boolean fireCover;
	private Boolean theftCover;

	// Natural disasters
	private Boolean floodCover;
	private Boolean earthquakeCover;
	private Boolean stormCover;

	private Boolean personalPropertyCover;
	private Boolean liabilityCover; // Third-party liability

	// Specific add-ons / riders
	private Boolean temporaryRelocationCover;
	private Boolean accidentalDamageCover;
	private Boolean jewelryCoverage;
	private Boolean homeAppliancesCoverage;

	// Financial / preference
	private String priority; // LOW_PREMIUM / BALANCED / MAX_COVER
	private Integer annualBudget;
	private Boolean existingPolicyPorting; // True if switching insurer

	public Boolean getFloodCover() {
		return floodCover;
	}

	public void setFloodCover(Boolean floodCover) {
		this.floodCover = floodCover;
	}

	public Boolean getEarthquakeCover() {
		return earthquakeCover;
	}

	public void setEarthquakeCover(Boolean earthquakeCover) {
		this.earthquakeCover = earthquakeCover;
	}

	public Boolean getStormCover() {
		return stormCover;
	}

	public void setStormCover(Boolean stormCover) {
		this.stormCover = stormCover;
	}

	public Boolean getTemporaryRelocationCover() {
		return temporaryRelocationCover;
	}

	public void setTemporaryRelocationCover(Boolean temporaryRelocationCover) {
		this.temporaryRelocationCover = temporaryRelocationCover;
	}

	public Boolean getAccidentalDamageCover() {
		return accidentalDamageCover;
	}

	public void setAccidentalDamageCover(Boolean accidentalDamageCover) {
		this.accidentalDamageCover = accidentalDamageCover;
	}

	public Boolean getJewelryCoverage() {
		return jewelryCoverage;
	}

	public void setJewelryCoverage(Boolean jewelryCoverage) {
		this.jewelryCoverage = jewelryCoverage;
	}

	public Boolean getHomeAppliancesCoverage() {
		return homeAppliancesCoverage;
	}

	public void setHomeAppliancesCoverage(Boolean homeAppliancesCoverage) {
		this.homeAppliancesCoverage = homeAppliancesCoverage;
	}

	public Integer getAnnualBudget() {
		return annualBudget;
	}

	public void setAnnualBudget(Integer annualBudget) {
		this.annualBudget = annualBudget;
	}

	public Integer getSumInsured() {
		return sumInsured;
	}

	public void setSumInsured(Integer sumInsured) {
		this.sumInsured = sumInsured;
	}

	public Boolean getFireCover() {
		return fireCover;
	}

	public void setFireCover(Boolean fireCover) {
		this.fireCover = fireCover;
	}

	public Boolean getTheftCover() {
		return theftCover;
	}

	public void setTheftCover(Boolean theftCover) {
		this.theftCover = theftCover;
	}

	public Boolean getPersonalPropertyCover() {
		return personalPropertyCover;
	}

	public void setPersonalPropertyCover(Boolean personalPropertyCover) {
		this.personalPropertyCover = personalPropertyCover;
	}

	public Boolean getLiabilityCover() {
		return liabilityCover;
	}

	public void setLiabilityCover(Boolean liabilityCover) {
		this.liabilityCover = liabilityCover;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Boolean getExistingPolicyPorting() {
		return existingPolicyPorting;
	}

	public void setExistingPolicyPorting(Boolean existingPolicyPorting) {
		this.existingPolicyPorting = existingPolicyPorting;
	}

}
