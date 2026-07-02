package com.rudra.Practice7;

public class Hello {
	
	Hai hai;
	Hello(){
		System.out.println("This is default constructor of Hello class");
	}
	
	public void setHai(Hai hai) {
		this.hai=hai;
	}
	
	void show() {
		System.out.println("Show in Hello class");
	}

}
