package main;
import java.text.DecimalFormat;

public class HomePolicy extends Policy {
	private double propertySqm;
	private boolean floodRisk;
	
	
	public HomePolicy() {
		super();
	}
	
	public HomePolicy(String policyId, String providerName, double coverageAmount, double propertySqm, boolean floodRisk) {
		super(policyId, providerName, coverageAmount);
		this.propertySqm = propertySqm;
		this.floodRisk = floodRisk;
	}
	
	public double getPropertySqm() {
		return propertySqm;
	}
	
	public boolean getFloodRisk() {
		return floodRisk;
	}
	
	public void setAge(double propertySqm) {
		this.propertySqm = propertySqm;
	}
	
	public void setPreExisting(boolean floodRisk) {
		this.floodRisk = floodRisk;
	}
	
	public double monthlyPremium() {
		double premium = getCoverageAmount() * 0.003 * (propertySqm / 50);
		//if the policy holder has a flood risk then increase the premium by 30%
		if (floodRisk) {
			premium = premium * 1.3;
		}
		return premium;
	}
	
	@Override
	public String toString() {
		//formats toString to be: ID Home ProviderName Coverage Premiums
		DecimalFormat formatter = new DecimalFormat("#,###.00");
		String coverage = String.format("£%s", formatter.format(getCoverageAmount()));
		String premium = String.format("£%s", formatter.format(monthlyPremium()));
		return String.format("%1s     Home       %2$-11s %3$-13s%4$s", getPolicyId(), getProviderName(), coverage, premium);
	}
	
}
