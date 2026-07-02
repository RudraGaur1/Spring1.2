package com.rudra.Springvdo4;

public class Hello {			//here we don't want to create object of this hello class outside this class
								// we will create a private Hello constructor and create a null object 
	
	static Hello hello = null;	//This line is declaring and initializing a static variable named hello of type Hello
	
	static {
		hello = new Hello(); 
		System.out.println("Hello in static block");
	}
	
	private Hello() {
		System.out.println("Hello in default constructor");
	}
	
	public static Hello getHello() {
		System.out.println("Hello in getHello Method");		//this is not a singleton because in this the hello is static but not final and can be initilized by another class of same package 
		return hello;
	}
	
	 public void show() {
		 System.out.println("Show in Hello");
	 }

}
