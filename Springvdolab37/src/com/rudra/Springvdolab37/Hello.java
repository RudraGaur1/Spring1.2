package com.rudra.Springvdolab37;

import javax.annotation.Resource;


public class Hello {
	@Resource(name="myhai2")
	Hai hai;
	
	public void show() {
		System.out.println("Hello show method");
		System.out.println(hai);
	}
	

}
