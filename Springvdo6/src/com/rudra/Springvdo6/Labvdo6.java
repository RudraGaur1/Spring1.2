package com.rudra.Springvdo6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Labvdo6 {
	
	
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);
		Customer cust = (Customer)ctx.getBean("mycust");
		System.out.println(cust);
		System.out.println(ctx.getBean("myacc"));
		
	}

}
