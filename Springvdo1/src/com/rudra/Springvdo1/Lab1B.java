	package com.rudra.Springvdo1;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Lab1B {
	
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);	//AnnotationConfigApplicationContext this is container 
		//ApplicationContext is a interface
		System.out.println("At the time of Starting Container");
		A aobj =(A) ctx.getBean("AO");
		
		//A aobj = (A) ctx.getBean("createA");			// in case we have not named the Bean
		
		aobj.m1();
		     
		A aobj1 = (A) ctx.getBean("AO");
		System.out.println(aobj == aobj1); 				// we are checking if the same instance is shared with every object creation
														// or not and the ans is yes because instance is created once and on singleton pattern
		B bobj1 = (B) ctx.getBean("createB");
		bobj1.m2();
		
		Hello h1 = (Hello) ctx.getBean("createHello");
		h1.show();
		
		
	}

}
