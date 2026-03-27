package main;
import java.text.DecimalFormat;

public class HealthPolicy extends Policy {
	private int age;
	private boolean preExisting;
	
	
	public HealthPolicy() {
		super();
	}
	
	public HealthPolicy(String policyId, String providerName, double coverageAmount, int age, boolean preExisting) {
		super(policyId, providerName, coverageAmount);
		this.age = age;
		this.preExisting = preExisting;
	}
	
	public int getAge() {
		return age;
	}
	
	public boolean getPreExisting() {
		return preExisting;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setPreExisting(boolean preExisting) {
		this.preExisting = preExisting;
	}
	
	public double monthlyPremium() {
		//depending on the age of the policy holder, alter monthly premium
		//less than 40 40: basic rate, between 40 and 60: increase by 50%, over 60: increase by 100%
		double premium;
		if (age < 40) {
			premium = getCoverageAmount() * 0.005;
		}
		else if (age < 60) {
			premium = getCoverageAmount() * 0.005 * 1.5;
		}
		else{
			premium = getCoverageAmount() * 0.005 * 2.0;
		}
		//if the policy holder has a preexisting condition, increase the premium by 20% on top of premium increase by age
		if (preExisting) {
			premium = premium * 1.2;
		}
		return premium;
	}
	
	@Override
	public String toString() {
		//formats toString to be: ID Health ProviderName Coverage Premiums
		DecimalFormat formatter = new DecimalFormat("#,###.00");
		String coverage = String.format("£%s", formatter.format(getCoverageAmount()));
		String premium = String.format("£%s", formatter.format(monthlyPremium()));
		return String.format("%1s     Health     %2$-11s %3$-13s%4$s", getPolicyId(), getProviderName(), coverage, premium);
	}
	
}
