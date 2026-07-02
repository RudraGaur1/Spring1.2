package com.rudra.practice7a;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;



public class Practice7A {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);
		System.out.println("Container is ready");
		Hello h3=(Hello) ctx.getBean("hello");
		h3.show();
	}

}
