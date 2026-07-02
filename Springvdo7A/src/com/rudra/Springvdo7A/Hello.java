package com.rudra.Springvdo7A;

public class Hello {
	Hai hai1;
	Hello(){
		System.out.println("Default constructor in Hello");
		
	}
	
	public void setHai(Hai hai) {
		System.out.println("SetHai in Hai");
		this.hai1=hai;
		
	}
	
	void show() {
		System.out.println("Show in Hello");
		System.out.println(hai1);
	}
	

}
