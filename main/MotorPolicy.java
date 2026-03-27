package main;
import java.text.DecimalFormat;

public class MotorPolicy extends Policy{
	private double vehicleValue;
	private int yearsNoClaims;
	
	public MotorPolicy() {
		super();
	}
	
	public MotorPolicy(String policyId, String providerName, double coverageAmount, double vehicleValue, int yearsNoClaims) {
		super(policyId, providerName, coverageAmount);
		this.vehicleValue = vehicleValue;
		this.yearsNoClaims = yearsNoClaims;
	}
	
	public double getVehicleValue() {
		return vehicleValue;
	}
	
	public int getYearsNoClaims() {
		return yearsNoClaims;
	}
	
	public void setVehicleValue(double vehicleValue) {
		this.vehicleValue = vehicleValue;
	}
	
	public void setYearsNoClaims(int yearsNoClaims) {
		this.yearsNoClaims = yearsNoClaims;
	}
	
	public double monthlyPremium() {
		//reduce the monthly premium to 50% if the policy holder has greater than 5 years without claims
		double discount;
		if (yearsNoClaims >= 5) {
			discount = 0.5;
		}
		//if years without claims is less than 5 then reduce monthly premium by the number of years * 10%
		else {
			discount = 1 - yearsNoClaims / 10.0;
		}
		return ((getCoverageAmount() * 0.004) + (vehicleValue * 0.002)) * discount;
	}
	
	@Override
	public String toString() {
		//formats toString to be: ID Motor ProviderName Coverage Premiums
		DecimalFormat formatter = new DecimalFormat("#,###.00");
		String coverage = String.format("£%s", formatter.format(getCoverageAmount()));
		String premium = String.format("£%s", formatter.format(monthlyPremium()));
		return String.format("%1s     Motor      %2$-11s %3$-13s%4$s", getPolicyId(), getProviderName(), coverage, premium);
	}
}
