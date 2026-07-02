package com.rudra.Springvdo1;

public class A {  //Bean A
	int a;
	String msg;
	
	public void setA(int a) {					//this is a setter method for int a
		System.out.println("Set-A in A");
		this.a = a;
	}
	

	public void setMsg(String msg) {			//this is a setter method for string msg
		System.out.println("Set-A in Msg");
		this.msg = msg;
	}
	
	
	@Override
	public String toString() {
		return "A [a=" + a + ", msg=" + msg + "]";
	}
	
	A() {
		System.out.println("Default Constructor in A");
	}
	void m1() {
		System.out.println("M1 in A");
	}

}
