package com.rudra.Springvdo11;

public class A {
	String msg;
	
	public void setMsg(String msg) {
		System.out.println("SetMsg in A");
		this.msg= msg;
	}
	
	
	@Override
	public String toString() {
		return "A [msg="+ msg+ "] in A";
	}

}
