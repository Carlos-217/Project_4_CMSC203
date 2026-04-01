/*
 * Class: CMSC203 
 * Instructor: Professor Tanveer
 * Description: A program that lets you create and store multiple properties, display their details, and calculate the total rent.

 * Due: 03/31/26
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Carlos Zamora
*/

package assignment4;

public class ManagementCompany {
	
	
	private String name;
	private String taxId;
	private Property[] properties;
	private int propertyCount;
	
	public static final int MAX_PROPERTIES = 5;
	
	
	
	public ManagementCompany(String name, String taxId) {
		
		this.name = name;
		this.taxId = taxId;
		
		
		properties = new Property[MAX_PROPERTIES];
		propertyCount = 0;
	}
	
	
	public ManagementCompany(ManagementCompany otherCompany) {
		
		name = otherCompany.name;
		taxId = otherCompany.taxId;
		propertyCount = otherCompany.propertyCount;
		
		properties = new Property[MAX_PROPERTIES];
		
		for(int i = 0; i < propertyCount; i++) {
			
			properties[i] = new Property(otherCompany.properties[i]);
		}
		
	}
	
	
	public int addProperty(Property property) {
		
		if(propertyCount == MAX_PROPERTIES) {
			return -1;
		}
		
		properties[propertyCount] = new Property(property);
		propertyCount++;
		
		return propertyCount - 1;
	}
	
	
	
	public double totalRent() {
		
		double total = 0.0;
		
		for(int i = 0; i < propertyCount; i++) {
			
			total = total + properties[i].getRentAmount();
			
		}
		
		return total;
	}
	
	
	
	public int getPropertyCount() {
		
		return propertyCount;
	}
	
	public String getName() {
		
		return name;
	
	}
	
	public String getTaxId() {
		
		return taxId;
		
	}
	
	public Property getProperty(int index) {
		
		return properties[index];
	}
	
	
	
	public String toString() {
		
		
		String result = name + " " + taxId + "\n";
		
		for(int i = 0; i < propertyCount; i++) {
			
			result += properties[i] + "\n";
		}
		
		result += "Total Rent: " + totalRent();
		
		return result; 
		
		
		
		
	}
	
	
	
	
	
	
	
}
