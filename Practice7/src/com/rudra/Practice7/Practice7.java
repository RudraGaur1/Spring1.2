package com.rudra.Practice7;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Practice7 {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);
		System.out.println("Container is ready");
		Hello h2 = (Hello) ctx.getBean("hello");
		h2.show();
		
	}

}
