package com.rudra.Springvdo9;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Labvdo9 {
	public static void main(String[] args) {
	ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);
	System.out.println("Container is Ready.....");
	Hello h1=(Hello)ctx.getBean("hello");
	h1.show();
	//B b2=(B)ctx.getBean("bo");
	//b2.bme();
			
	}

}

