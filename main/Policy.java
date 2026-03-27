package main;

public abstract class Policy {
	private String policyId;
	private String providerName;
	private double coverageAmount;
	
	public Policy() {
		//creates default values for all policies should no values be provided in a constructor
		policyId = "CL-000";
		providerName = "Placeholder";
		coverageAmount = 0.0;
	}
	
	public Policy(String policyId, String providerName, double coverageAmount) {
		this.policyId = policyId;
		this.providerName = providerName;
		this.coverageAmount = coverageAmount;
	}
	
	//setters and getters
	
	public String getPolicyId() {
		return policyId;
	}
	
	public String getProviderName() {
		return providerName;
	}
	
	public double getCoverageAmount() {
		return coverageAmount;
	}
	
	public void setPolicyId(String policyId) {
		this.policyId = policyId;
	}
	
	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}
	
	public void setCoverageAmount(double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}
	
	abstract double monthlyPremium();
	
	public String toString() {
		//formats tostring for undefined policy type
		return String.format("%s   N/A   %s   %.2f   N/A", policyId, providerName, coverageAmount);
	}
}
