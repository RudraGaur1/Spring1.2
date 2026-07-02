package com.rudra.Springvdo7A;

import org.springframework.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;  

public class lab7A {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JTCAppConfig.class);
		System.out.println("Container is ready");
		Hello h = (Hello) ctx.getBean("hello");
		h.show();
	}

}
