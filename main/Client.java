package main;

public class Client implements Assessable{
	private String clientId;
	private String clientName;
	private double monthlyIncome;
	private Policy[] policies = new Policy[5];
	
	public Client() {
		//default values for client
		clientId = "CL-000";
		clientName = "Name";
		monthlyIncome = 0.0;
	}
	
	public Client(String clientId, String clientName, double monthlyIncome) {
		//inputed values for client
		this.clientId = clientId;
		this.clientName = clientName;
		this.monthlyIncome = monthlyIncome;
	}
	
	//getters and setters
	public String getClientId() {
		return clientId;
	}
	
	public String getClientName() {
		return clientName;
	}
	
	public double getMonthlyIncome() {
		return monthlyIncome;
	}
	
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
	
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}
	
	public void setMonthlyIncome(double monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}
	
	public Policy getPolicy(int index) {
		return policies[index];
	}
	
	//counts the number of policies the client has that have been registered
	public int getPolicyCount() {
		int count = 0;
		for (int i = 0; i < 5; i++) {
			if (policies[i] != null) {
				count++;
			}
		}
		return count;
	}
	
	//used to check if a policy already exists in this client
	public boolean policyExists(String policyId) {
		for (int i = 0; i < 5; i++) {
			if (policies[i] != null && policies[i].getPolicyId().equals(policyId)) {
				System.out.println("Exception: Policy ID rule check failed: Policy ID already exists.\nPlease input a unique policy ID for this client.\n");
				return true;
			}
		}
		return false;
	}
	
	public void addPolicy(Policy policy) {
		//try adding policy to client
		try {
			System.out.println("Adding policy to client " + clientId + "...");
			//verify that the client has an open policy slot
			int count = 0;
			while (count < 5 && policies[count] != null) {
				count++;
			}
			assert count < 5;
			policies[count] = policy;
			System.out.println("Policy successfully added to " + clientId + ".");
		}
		//handles errors for it exceeds policy count
		catch (AssertionError e) {
			System.out.println("Exception: Policy rule check failed: Maximum policy count reached for this client.\nPlease remove a policy from this client before adding a new policy.\n");
		}
		//no matter what display returning to menu
		finally {
			System.out.println("Returning to menu.\n");
		}
		
	}
	
	//return the policy adjusting the input to be 0 indexed
	public void removePolicy(int index) {
		policies[index - 1] = null;
	}
	
	//checks if client is currently is within their coverage limit
	public boolean isWithinCoverageLimit() {
		double totalPremiums = 0;
		for (int i = 0; i < 5; i++) {
			if (policies[i] != null) {
				totalPremiums = totalPremiums + policies[i].monthlyPremium();
			}
		}
		if (totalPremiums > monthlyIncome * 0.4) {
			return false;
		}
		return true;
	}
	
	//prints the summary of the client in format:
	/*
	 * Client: id, name, Income: income/Month, Policies: n/5
	 * Within coverage limit: YES/NO (total premiums/coverage limit)
	 * PolicyID Provider Coverage MonthlyPremium
	 * policyid provider coverage monthlypremium
	 * 
	 * --------------------------------------------------------------------
	 * where capitalised words are titles and lowercase words are variables
	 */
	public void printSummary() {
		int count = 0;
		double totalPremiums = 0;
		//gets total value of all premiums foreach policy for this client
		for (int i = 0; i < 5; i++) {
			if (policies[i] != null) {
				count++;
				totalPremiums = totalPremiums + policies[i].monthlyPremium();
			}
		}
		//checks if within coverage limit
		String coverageLimit = "NO";
		if (isWithinCoverageLimit()) {
			coverageLimit = "YES";
		}
		//outputs client details
		System.out.println("Client: " + clientId + "   " + clientName + "   Income: £" + monthlyIncome + "/Month   Policies: " + count + "/5");
		System.out.println(String.format("Within coverage limit - %1s   (Total premium: £%2.2f / Limit: £%3.2f)\n", coverageLimit, totalPremiums, monthlyIncome * 0.4));
		System.out.println("   PolicyID   Type       Provider    Coverage     MonthlyPremium");
		//outputs all policies details for this client
		for (int i = 0; i < 5; i++) {
			if (policies[i] != null) {
				System.out.println("   " + policies[i].toString());
			}
		}
		//creates a separator at the end
		System.out.println("\n-------------------------------------------------------------------------\n");
	}
}
