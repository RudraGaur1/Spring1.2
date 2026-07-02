package com.rudra.Springvdolab36;

import javax.annotation.Resource;


public class Hello {
	
		@Resource
		Hai hai;		
		public void show() {
			System.out.println("Hello in show()");
			System.out.println(hai);
		}
	

}
