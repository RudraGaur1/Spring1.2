package com.rudra.PracticeSpring6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Practice6 {
	
	public static void main(String[] args) {
		ApplicationContext ctx=new AnnotationConfigApplicationContext(JTCApConfig.class);
		Customer cust=(Customer)ctx.getBean("mycust");
		System.out.println(cust);
		//System.out.println(ctx.getBean("myacc"));
	}
	
	

}
