package com.rudra.Springvdo1;

public class Lab1A {		// if we are not using spring then we have to do like this and without spring we have to initialize the object every time to use these classes
	public static void main(String[] args) {
		A ao= new A();
		ao.setA(99);
		ao.setMsg("Hello A");
		
		B bo= new B(909,"I'm B");   
		
		Hello h= new Hello(bo);
		h.setAobj(ao);
		h.show();
	}

}
