package assignment4;

public class PropertyDriver {

	public static void main(String[] args) {
		
		ManagementCompany company = new ManagementCompany("Monkey Inc.", "MKY-001");
		
		
		// creates Property objects
		Property p1 = new Property("Banana Tower", "Jungle City", 2000.0, "Monkey Inc.");
		Property p2 = new Property("Treehouse Plaza", "Rainforest", 1800.0, "Monkey Inc.");
		Property p3 = new Property("Coconut Center", "Island Bay", 2200.0, "Monkey Inc.");
		
		//adds properties to company 
		company.addProperty(p1);
		company.addProperty(p2);
		company.addProperty(p3);
		
		
		// use of copy constructor
		ManagementCompany copiedCompany = new ManagementCompany(company);
		
		
		
		
		//prints out original company content
		
		System.out.println("Original Company:");
		System.out.println(company);
		
		
		//prints out copied company
		
		System.out.println("\nCopied Company:");
		System.out.println(copiedCompany);
		
		
		//displays total rent
		
		System.out.println("\nTotal Rent (Original): " + company.totalRent());
		System.out.println("Total Rent (Copy): " + copiedCompany.totalRent());
		
		
		
		//Programmer Info
		
		System.out.println("\n\nProgrammer: Carlos Zamora\nProject 4\nDue Date: 03/31/26");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
