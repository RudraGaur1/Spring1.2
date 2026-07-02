package com.rudra.practice7a;

public class Hello {
	Hai hai;
	
	Hello(){
		System.out.println("This is Default Constructor of Hello class");
		
	}
	
	public void setHai(Hai hai) {
		System.out.println("Set Hai in Hello ");
		this.hai=hai;
	}
	
	void show() {
		System.out.println("Show in Hello");
	}

}
