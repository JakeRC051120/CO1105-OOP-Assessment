package main;
import java.util.Scanner;

public class InsureRight {

	public static void main(String[] args) {
		//running determines if the menu continues to display and is always true until the program is exited
		boolean running = true;
		//input is used to take the user's input
		Scanner input = new Scanner(System.in);
		//clients stores all clients the system will hold
		Client[] clients = new Client[] {};
		while (running) {
			//display menu to user and take choice
			System.out.println("(a) Register a new client   (b) Add policy to client   (c) Remove policy from client   (d) Print client's details   (e) Print all client's details   (f) Exit");
			System.out.print("Option: ");
			//tolowercase used here to make options not case sensitive
			String choice = input.nextLine().toLowerCase();
			//each option runs its relevant function
			switch (choice) {
				//Register a new client
				case "a": {
					clients = registerClient(clients, input);
					break;
				}
				//Add policy to client
				case "b": {
					clients = addPolicy(clients, input);
					break;
				}
				//Remove policy from client
				case "c": {
					clients = removePolicy(clients, input);
					break;
				}
				//Print clients details
				case "d": {
					printClientDetails(clients, input);
					break;
				}
				//Print all clients details
				case "e": {
					printAllAssessableDetails(clients);
					break;
				}
				//Exit program
				case "f": {
					//since so little code here, function not used
					System.out.println("Goodbye.");
					running = false;
					break;
				}
				//handles all invalid inputs
				default:
					System.out.println("Invalid option.");
			}
		}
		//closes input
		input.close();

	}
	
	//methods for doing functionality of menu
	
	private static Client[] registerClient(Client[] clients, Scanner input) {
		//get clientid from user
		String clientId = getClientId(input);
		//handles invalid output from getClientId method
		if (clientId.equals("")) {
			return clients;
		}
		//validate that a client with that id does not already exist
		for (int i = 0; i < clients.length; i++) {
			if (clients[i].getClientId().equals(clientId)) {
				System.out.println("Exception: Client ID rule check violated: That Client ID already exists.\nPlease enter a valid Client ID.\n");
				return clients;
			}
		}
		//gets client name from user, no validation as it is a persons name
		System.out.print("Client Name: ");
		String clientName = input.nextLine();
		//gets monthly income from user
		System.out.print("Monthly Income: ");
		//validates number inputted by user and then adds the client to clients using inputed information
		try {
			double monthlyIncome = Double.parseDouble(input.nextLine());
			assert monthlyIncome > 0;
			System.out.println("Adding client " + clientId + " to system...");
			//creates new array of clients with 1 extra space for clients
			Client[] newclients = new Client[clients.length + 1];
			//sets the final item in the new array to the new client
			newclients[clients.length] = new Client(clientId, clientName, monthlyIncome);
			//copies all clients from original array to new array
			System.arraycopy(clients, 0, newclients, 0, clients.length);
			System.out.println("Client " + clientId + " successfully added to system.");
			//returns new array instead of old array
			return newclients;
		}
		//handles user entering non number
		catch (NumberFormatException e) {
			System.out.println("Adding client " + clientId + " to system...");
			System.out.println("Exception: " + e + "\nPlease enter a valid number.\n");
		}
		//handles user entering value below 0
		catch (AssertionError e) {	
			System.out.println("Exception: Income rule check failed: Income must be positive.\nPlease try again.\n");
		}
		return clients;
	}
	
	private static Client[] addPolicy(Client[] clients, Scanner input) {
		//get clientid from user then finds the index in the clients array
		int clientIndex = getClientIndex(clients, input);
		//handles invalid output from getClientIndex method
		if (clientIndex == -1) {
			return clients;
		}
		//get policy details from user
		String policyId = getPolicyId(input);
		//handles invalid output from getPoloicyId method
		if (policyId.equals("")) {
			return clients;
		}
		//checks that policyId exists in the client given
		if (clients[clientIndex].policyExists(policyId)) {
			return clients;
		}
		//gets provider name from user, no validation as persons name
		System.out.print("Provider Name: ");
		String policyProvider = input.nextLine();
		//gets coverage amount from user
		System.out.print("Coverage Amount: ");
		double coverageAmount;
		//validates coverage amount inputed by user
		try {
			coverageAmount = Double.parseDouble(input.nextLine());
			assert coverageAmount > 0;
		}
		//handles user inputting non number
		catch (NumberFormatException e) {
			System.out.println("Exception: " + e + "\nPlease enter a valid number.\n");
			return clients;
		}
		//handles user inputting non positive number
		catch (AssertionError e) {
			System.out.println("Exception: Coverage check failed: Coverage amount must be greater than 0.\nPlease try again.\n");
			return clients;
		}
		//gets policy type from user
		System.out.print("Policy Type: ");
		//makes input not case sensitive
		String policyType = input.nextLine().toLowerCase();
		//set the policy type
		Policy policy = null;
		//executes method based on policy type inputed to get each type's specific information and passing generic information
		//these methods will return null if they receive an invalid input
		switch (policyType) {
			case "health":
				policy = addHealthPolicy(policyId, policyProvider, coverageAmount, input);
				break;
			case "motor":
				policy = addMotorPolicy(policyId, policyProvider, coverageAmount, input);
				break;
			case "home":
				policy = addHomePolicy(policyId, policyProvider, coverageAmount, input);
				break;
			//handles all invalid policy type inputs
			default:
				System.out.println("Exception: Policy type rule check failed: Invalid policy type (Health/Motor/Home).\nPlease enter a valid input.\n");
				break;
			
		}
		//checks that the methods did not receive an invalid input and then adds the policy to the client
		if (policy != null) {
			clients[clientIndex].addPolicy(policy);
		}
		return clients;
	}
	
	private static Client[] removePolicy(Client[] clients, Scanner input) {
		//gets client index from user
		int clientIndex = getClientIndex(clients, input);
		//handles invalid output from getClientIndex method
		if (clientIndex == -1) {
			return clients;
		}
		//remove policy by id or by index
		System.out.println("(a) By policy id  (b) By index");
		String searchChoice = input.nextLine();
		int policyIndex = -1;
		//executes functionality based on choice
		switch (searchChoice) {
			//by id
			case "a":
				//gets policyid from user
				String policyId = getPolicyId(input);
				//handles invalid output from getPolicyId method
				if (policyId.equals("")) {
					break;
				}
				//searches for given policyid in client
				for (int i = 0; i < 5; i++) {
					if (clients[clientIndex].getPolicy(i) != null && clients[clientIndex].getPolicy(i).getPolicyId().equals(policyId)) {
						policyIndex = i;
						break;
					}
				}
				//if policyid could not be found display error
				if (policyIndex == -1) {
					System.out.println("Exception: Policy ID rule check failed: Could not find policy with that policy ID.\nPlease try again.\n");
				}
				break;
			//by index
			case "b":
				//gets an index from the user
				System.out.print("Index (1-5): ");
				try {
					policyIndex = Integer.parseInt(input.nextLine());
					//validate number within array
					assert policyIndex < 6: "Index too high.";
					assert policyIndex > 0: "Index must be positive.";
					
				}
				//handles user inputting non number
				catch (NumberFormatException e) {
					System.out.println("Exception: " + e + "\nPlease enter a valid number.");
					return clients;
				}
				//handles inputed number being outside of the array
				catch (AssertionError e) {
					System.out.println("Exception: Policy rule check failed: " + e.getMessage() + "\nPlease enter a valid index.\n");
					return clients;
				}
				break;
			//handles invalid user input
			default:
				System.out.println("Exception: Policy index rule check failed: invalid option.\nPlease provide a valid input.\n");
				return clients;
		}
		//remove the policy once validated
		clients[clientIndex].removePolicy(policyIndex);
		System.out.println("Policy successfully removed from client.\n");
		return clients;
	}
	
	private static void printClientDetails(Client[] clients, Scanner input) {
		//gets client index from user
		int clientIndex = getClientIndex(clients, input);
		//handles invalid output of getClientIndex method
		if (clientIndex == -1) {
			return;
		}
		clients[clientIndex].printSummary();
	}
	
	//assessable used here as only assessable methods required making method more generic
	private static void printAllAssessableDetails(Assessable[] assessables) {
		//prints all client details
		for (int i = 0; i < assessables.length; i++) {
			assessables[i].printSummary();
		}
	}
	
	//methods required by other methods
	
	//for addPolicy
	
	private static Policy addHealthPolicy(String policyId, String policyProvider, double coverageAmount, Scanner input) {
		//gets age from user
		System.out.print("Age: ");
		int age;
		//validates age
		try {
			age = Integer.parseInt(input.nextLine());
			assert age > 0;
		}

		//being within coverage is not validated as the client checks if it is valid when displaying so if a client exceeds the limit it will display
		//"NO" when printsummary is used as implied by the example outputs

		//handles the user inputting non number
		catch (NumberFormatException e) {
			System.out.println("Exception: " + e + "\nPlease enter a valid whole number.\n");
			input.close();
			return null;
		}
		//handles user inputting non positive number
		catch (AssertionError e) {
			System.out.println("Exception: Age rule check failed: Must be greater than 0.\nPlease try again.\n");
			return null;
		}
		//gets preexisting condition from user
		System.out.print("Pre Existing Condition (True/False): ");
		//tolowercase used here to handle capitalisation
		String preExisting = input.nextLine().toLowerCase();
		//returns new health policy with a preexisting condition
		if (preExisting.equals("true")) {
			return new HealthPolicy(policyId, policyProvider, coverageAmount, age, true);
		}
		//returns new health policy without a preexisting condition
		else if (preExisting.equals("false")) {
			return new HealthPolicy(policyId, policyProvider, coverageAmount, age, false);
		}
		//handles user entering something other than true or false
		else {
			System.out.println("Exception: Pre existing condition rule check failed: Invalid value for pre existing condition (True/False).\nPlease try again.\n");
			return null;
		}
	}
	
	private static Policy addMotorPolicy(String policyId, String providerName, double coverageAmount, Scanner input) {
		//gets vehicle value from user
		System.out.print("Vehicle Value: ");
		double vehicleValue;
		//validates vehicle value
		try {
			vehicleValue = Double.parseDouble(input.nextLine());
			assert vehicleValue > 0;
		}
		//handles vehicle value not being a number
		catch (NumberFormatException e) {
			System.out.println("Exception: " + e + "\nPlease enter a valid number.");
			return null;
		}
		//handles vehicle value being not a positive number
		catch (AssertionError e) {
			System.out.println("Exception: Vehicle value rule check failed: Value must be a positive number.\nPlease try again.\n");
			return null;
		}
		//gets number of years with no claims
		System.out.print("Years With No Claims: ");
		int yearsNoClaims;
		try {
			yearsNoClaims = Integer.parseInt(input.nextLine());
			assert yearsNoClaims > 0;
		}
		//handles yearsNoClaims not being a number
		catch (NumberFormatException e) {
			System.out.println("Exception: " + e + "\nPlease enter a valid number.\n");
			return null;
		}
		//handles yearsNoClaims not being a positive number
		catch (AssertionError e) {
			System.out.println("Exception: Years with no claims rule check failed: Value must be a positive number.\nPlease try again.\n");
			return null;
		}
		//creates a new 
		return new MotorPolicy(policyId, providerName, coverageAmount, vehicleValue, yearsNoClaims);
	}
	
	private static Policy addHomePolicy(String policyId, String providerName, double coverageAmount, Scanner input) {
		//get square meterage of property from user
		System.out.print("Property Square Meterage: ");
		double propertySqm;
		//validates propertySqm
		try {
			propertySqm = Double.parseDouble(input.nextLine());
			assert propertySqm > 0;
		}
		//handles user inputting non number
		catch (NumberFormatException e) {
			System.out.println("Exception: " + e + "\nPlease enter a valid number.\n");
			return null;
		}
		//handles user inputting non positive number
		catch (AssertionError e) {
			System.out.println("Exception: Property square meterage rule check failed: Must be greater than 0.\nPlease try again.\n");
			return null;
		}
		//gets if the property is a flood risk or not from user
		System.out.print("Flood Risk (True/False): ");
		//makes input not case sensitive with tolowercase
		String floodRisk = input.nextLine().toLowerCase();
		//if user inputs true returns new policy with flood risk set to true
		if (floodRisk.equals("true")) {
			return new HomePolicy(policyId, providerName, coverageAmount, propertySqm, true);
		}
		//if user inputs false returns new policy with flood risk set to false
		else if (floodRisk.equals("false")) {
			return new HomePolicy(policyId, providerName, coverageAmount, propertySqm, false);
		}
		//handles user entering invalid value
		else {
			System.out.println("Exception Flood risk rule check failed: Invalid value for flood risk (True/False).\nPlease try again.\n");
			return null;
		}
	}
	
	//for multiple
	
	private static String getClientId(Scanner input) {
		//request client id from user
		System.out.print("Client ID: ");
		String clientId = input.nextLine();
		//validates the client id is correctly formatted to be CL-XXX where the xs are numbers, this is case sensitive since it is a specifically formatted code
		if (!clientId.matches("CL-\\d{3}")) {
			System.out.println("Exception: Client ID rule check failed: Client ID should fit format CL-XXX.\nPlease try again.\n");
			return "";
		}
		return clientId;
	}
	
	private static String getPolicyId(Scanner input) {
		//request policy id from user
		System.out.print("Policy ID: ");
		String policyId = input.nextLine();
		//validates the policy id is correctly formatted to be PL-XXX where the xs are numbers, this is case sensitive since it is a specifically formatted code
		if (!policyId.matches("PL-\\d{3}")) {
			System.out.println("Exception: Policy ID rule check failed: Policy ID should fit format PL-XXX.\nPlease try again.\n");
			return "";
		}
		return policyId;
	}
	
	private static int getClientIndex(Client[] clients, Scanner input) {
		//gets clientid from user
		String clientId = getClientId(input);
		//handles invalid client id
		if (clientId.equals("")) {
			return -1;
		}
		//find client to add policy to
		int clientIndex = -1;
		for (int i = 0; i < clients.length; i++) {
			if (clients[i].getClientId().equals(clientId)) {
				clientIndex = i;
				break;
			}
		}
		//if client could not be found display error
		if (clientIndex == -1) {
			System.out.println("Exception: Client ID rule check failed: Could not find client with that client ID.\nPlease try again.\n");
		}
		return clientIndex;
	}

}
