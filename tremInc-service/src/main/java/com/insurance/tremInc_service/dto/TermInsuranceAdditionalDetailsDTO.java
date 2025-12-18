package com.insurance.tremInc_service.dto;

public class TermInsuranceAdditionalDetailsDTO {

	private Integer sumAssured;
	private Integer policyTermYears;
	private String premiumPaymentType; // REGULAR / LIMITED / SINGLE
	private Boolean criticalIllnessRider;
	private Boolean accidentalDeathBenefit;
	private Boolean waiverOfPremium;
	private String priority; // LOW_PREMIUM / BALANCED / MAX_COVER
	private Boolean existingPolicyPorting;

	public Integer getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(Integer sumAssured) {
		this.sumAssured = sumAssured;
	}

	public Integer getPolicyTermYears() {
		return policyTermYears;
	}

	public void setPolicyTermYears(Integer policyTermYears) {
		this.policyTermYears = policyTermYears;
	}

	public String getPremiumPaymentType() {
		return premiumPaymentType;
	}

	public void setPremiumPaymentType(String premiumPaymentType) {
		this.premiumPaymentType = premiumPaymentType;
	}

	public Boolean getCriticalIllnessRider() {
		return criticalIllnessRider;
	}

	public void setCriticalIllnessRider(Boolean criticalIllnessRider) {
		this.criticalIllnessRider = criticalIllnessRider;
	}

	public Boolean getAccidentalDeathBenefit() {
		return accidentalDeathBenefit;
	}

	public void setAccidentalDeathBenefit(Boolean accidentalDeathBenefit) {
		this.accidentalDeathBenefit = accidentalDeathBenefit;
	}

	public Boolean getWaiverOfPremium() {
		return waiverOfPremium;
	}

	public void setWaiverOfPremium(Boolean waiverOfPremium) {
		this.waiverOfPremium = waiverOfPremium;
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
