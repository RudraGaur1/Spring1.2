package com.rudra.Springvdolab37;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Lab37 {
	
	public static void main(String[] args) {
		ApplicationContext ctx=new AnnotationConfigApplicationContext(JTCAppConfig.class); 
		System.out.println("Spring Container is Ready");
		
		
		Hello hello=(Hello) ctx.getBean("myhello");
		hello.show();
	}


}
