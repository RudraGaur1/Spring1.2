package com.rudra.Springvdo5B;

public class Hello {
	A aobj;
	B bobj;
	
	public Hello(A aobj, B bobj) {
		System.out.println("Hello in Hello");
		this.aobj=aobj;
		this.bobj=bobj;
	} 
	
	
	void showHello() {
		System.out.println("ShowHello in Hello");
		aobj.showA();
		bobj.showB();
	}

}
