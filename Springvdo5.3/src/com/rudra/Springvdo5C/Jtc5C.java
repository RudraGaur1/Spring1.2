package com.rudra.Springvdo5C;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Jtc5C {
	public static void main(String[] args) {
		ApplicationContext ctx=new AnnotationConfigApplicationContext(JTCAppConfig1.class);
		//this is the first method configuring multiple configuration classes
		System.out.println("Now the Spring Container is ready");
		
		
		Hello hello= (Hello)ctx.getBean("hello");
		hello.showHello();
		Hai hai=(Hai)ctx.getBean("hai");
		hai.showHai();
		
	}

}
