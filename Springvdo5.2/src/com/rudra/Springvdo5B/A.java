package com.rudra.Springvdo5B;

public class A {
	
	private int a;
	private String msg;
	
	{
		System.out.println("IB in A");
		
	}

	public int getA() {
		
		
		return a;
	}

	public void setA(int a) {
		System.out.println("A in Setter method");
		this.a = a;
	}

	public String getMsg() {
		
		return msg;
	}

	public void setMsg(String msg) {
		System.out.println("Msg in Setter Method");
		this.msg = msg;
	}

	void showA() {
		System.out.println("Show in A");
		System.out.println(a);
		System.out.println(msg);
	}

}
