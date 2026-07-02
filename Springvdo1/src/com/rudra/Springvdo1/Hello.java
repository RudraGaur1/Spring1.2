package com.rudra.Springvdo1;

public class Hello {
	
	A aobj;
	
	B bobj;
	
	public void setAobj(A aobj) {						//we are using setter method for this as we have written setter method in A  
		System.out.println("Set Aobj in Hello");
		this.aobj= aobj;
	}
	
	
	Hello(B bobj){ 											//The dependency is mandatory we are using constructor here

															//You want the class to be immutable or thread-safe.
		System.out.println("Hello(B bobj) in Hello");
		this.bobj= bobj;
	}
	
	
	
	void show() {
		System.out.println("Show in Hello");
		System.out.println(aobj);
		System.out.println(bobj);
		
		
	}

}
