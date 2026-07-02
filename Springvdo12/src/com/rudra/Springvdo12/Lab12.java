package com.rudra.Springvdo12;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Lab12 {
	
	public static void main(String[] args) {
		AbstractApplicationContext ctx=new AnnotationConfigApplicationContext(JTCAppConfig.class);
		System.out.println("Container is Ready.....");
		Hello h1=(Hello) ctx.getBean("myHello");
		h1.showHello();
		System.out.println("***********\n");
		
		ctx.close();
		ctx.registerShutdownHook();
				
				
	}

}
