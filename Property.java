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

public class Property {
	
	
	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;
	
	
	
	
	
	
	public Property() {
		
		propertyName = "";
		city = "";
		rentAmount = 0;
		owner = "";
		
	}
	
	public Property(String propertyName, String city, double rentAmount, String owner) {

		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		
	}
	
	
	public Property(Property otherProperty) {
		
		propertyName = otherProperty.propertyName;
		city = otherProperty.city;
		rentAmount = otherProperty.rentAmount;
		owner = otherProperty.owner;
		
		
	}
	
	
	public String getPropertyName() {
		
		return propertyName;
		
	}
	
	
	public String getCity() {
		
		return city;
	}
	
	
	public double getRentAmount() {
		
		return rentAmount;
	}
	
	
	public String getOwner() {
		
		return owner;
	}
	
	
	public void setPropertyName(String newPropertyName) {
		
		propertyName = newPropertyName;
	}
	
	public void setCity(String newCity) {
		
		city = newCity;
	}
	
	public void setRentAmount(double newRentAmount) {
		
		rentAmount = newRentAmount;
	}
	
	public void setOwner(String newOwner) {
		
		owner = newOwner;
	}
	
	
	public String toString() {
		
		return "Property Name: " + propertyName + ", City: " + city + ", Rent: " + rentAmount + ", Owner: " + owner;
	}
	
	
	
}