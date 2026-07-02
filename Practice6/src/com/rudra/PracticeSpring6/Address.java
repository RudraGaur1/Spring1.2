package com.rudra.PracticeSpring6;

public class Address {
	
	private String street;
	private String city;
	private String state;
	
	
	public String getStreet(){
		return street;
	}	
	
	public void setStreet(String street) {
		this.street= street;
	}
	
	public String getCity() {
		return city;
		
	}
	
	public void setCity(String city) {
		this.city=city;
	}
	
	public String getState() {
		return state;
	}
	
	public void setState(String state) {
		this.state=state;
	}
	
	@Override
	public String toString() {
		return "Address is: Street: \n" +street+" \n City:  " + city+" \n State: "+ state + "]";
	}
	

}
