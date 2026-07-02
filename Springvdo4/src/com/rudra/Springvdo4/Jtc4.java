package com.rudra.Springvdo4;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;


public class Jtc4 {
	public static void main(String[] args) {	
		ApplicationContext ctx= new AnnotationConfigApplicationContext(JTCAppConfig.class);
		System.out.println("Spring Container is Ready....");
	
		Hello h1= (Hello)ctx.getBean("createHello");
		Hello h2= (Hello)ctx.getBean("createHello");
		
		Hai hai = (Hai)ctx.getBean("createHai");
		Hai hai2=(Hai) ctx.getBean("create Hai");
		System.out.println(h1==h2);
		System.out.println("is instances of Hello are equal: ");
		
		System.out.println(hai==hai2);
		
		Runtime r1= (Runtime) ctx.getBean("createRuntime");
		
	}
	
}
