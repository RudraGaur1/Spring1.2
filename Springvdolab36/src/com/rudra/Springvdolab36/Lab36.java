package com.rudra.Springvdolab36;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Lab36 {
	
	public static void main(String[] args) {
		ApplicationContext ctx=new AnnotationConfigApplicationContext(JTCAppConfig.class); 
		System.out.println("Spring Container is Ready");
		
		
		Hello hello=(Hello) ctx.getBean("myhello");
		hello.show();
	}

}
