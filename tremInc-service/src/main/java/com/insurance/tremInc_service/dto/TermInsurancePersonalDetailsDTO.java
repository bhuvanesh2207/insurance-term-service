package com.insurance.tremInc_service.dto;

import java.util.List;

public class TermInsurancePersonalDetailsDTO {
	private String fullName;
	private Integer age;
	private String gender; // MALE / FEMALE / OTHER
	private String maritalStatus; // SINGLE / MARRIED / OTHER
	private Integer dependents; // Number of children / dependents
	private Double annualIncome; // For affordability
	private Boolean smoker;
	private Boolean alcoholConsumption;
	private List<String> preExistingMedicalConditions; // Diabetes, Hypertension, etc.
	private String occupationType;

	public String getOccupationType() {
		return occupationType;
	}

	public void setOccupationType(String occupationType) {
		this.occupationType = occupationType;
	}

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

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public Integer getDependents() {
		return dependents;
	}

	public void setDependents(Integer dependents) {
		this.dependents = dependents;
	}

	public Double getAnnualIncome() {
		return annualIncome;
	}

	public void setAnnualIncome(Double annualIncome) {
		this.annualIncome = annualIncome;
	}

	public Boolean getSmoker() {
		return smoker;
	}

	public void setSmoker(Boolean smoker) {
		this.smoker = smoker;
	}

	public Boolean getAlcoholConsumption() {
		return alcoholConsumption;
	}

	public void setAlcoholConsumption(Boolean alcoholConsumption) {
		this.alcoholConsumption = alcoholConsumption;
	}

	public List<String> getPreExistingMedicalConditions() {
		return preExistingMedicalConditions;
	}

	public void setPreExistingMedicalConditions(List<String> preExistingMedicalConditions) {
		this.preExistingMedicalConditions = preExistingMedicalConditions;
	}

}
