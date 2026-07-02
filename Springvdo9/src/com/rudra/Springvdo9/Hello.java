package com.rudra.Springvdo9;

public class Hello {
	A a1;
	CustomerDAO cdao; 
	
	public void setA1(A a1) {
		System.out.println("Set A in Hello");
		this.a1= a1;
		
	}
	
	public void setCdao(CustomerDAO cdao) {
		System.out.println("Set cdao in Hello");
		
		this.cdao=cdao;
	}
	
	void show() {
		System.out.println("Show in Hello");
		System.out.println(a1);
		System.out.println(cdao); 
	}

}
