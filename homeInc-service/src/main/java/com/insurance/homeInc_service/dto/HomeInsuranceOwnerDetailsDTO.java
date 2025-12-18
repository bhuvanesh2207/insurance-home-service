package com.insurance.homeInc_service.dto;

public class HomeInsuranceOwnerDetailsDTO {
	private String fullName;
	private Integer age;
	private String gender; // MALE / FEMALE / OTHER
	private String contactNumber;
	private String email;
	private Boolean previousClaims;

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Boolean getPreviousClaims() {
		return previousClaims;
	}

	public void setPreviousClaims(Boolean previousClaims) {
		this.previousClaims = previousClaims;
	}

}
