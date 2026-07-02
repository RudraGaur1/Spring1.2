package com.rudra.Springvdo7;

public class Hello {
	Hai hai;
	Hello(){
		System.out.println("Default constructor in Hello");
		
	}
	
	public void setHai(Hai hai) {
		/*
		 Why the parameter Hai hai?
			This is explicit wiring
				
			The parameter represents the object that you want to inject into your Hello class.

			It tells the method: “Hey, I need a Hai object from somewhere, and I’ll assign it to this field inside Hello.”
		 	
		 	Think of this like 
		 	
		 	Hello h = new Hello();   // create Hello object
			Hai myHai = new Hai();   // create Hai object
			h.setHai(myHai);         // inject Hai into Hello
		 */
		System.out.println("SetHai in Hai");
		this.hai=hai;
		
	}
	
	void show() {
		System.out.println("Show in Hello");
	}
	

}
