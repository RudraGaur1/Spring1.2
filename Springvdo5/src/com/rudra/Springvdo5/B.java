package com.rudra.Springvdo5;

public class B {
	int b;
	String str;
	
	
	public B(int b, String str) {
		System.out.println("B in default Constructor B");
		this.b=b;
		this.str=str;
	}
	
	
	void showB() {
		System.out.println("Show B");
		System.out.println(b);
		System.out.println(str);
	}

}
