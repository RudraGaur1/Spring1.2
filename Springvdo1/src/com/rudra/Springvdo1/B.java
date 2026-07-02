package com.rudra.Springvdo1;

public class B {// Bean B
	
	int b;
	String str;
	
	public B(int b, String str) {
		System.out.println("2 param constructor in B");
		this.b=b;
		this.str=str;
	}
	
	@Override
	public String toString() {
		return "B [b=" + b + ", str=" + str + "]";
	}

	void m2() {
		System.out.println("M2 in B");
	}

}
