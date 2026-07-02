package com.rudra.Springvdo5C;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.Bean;


@Configuration
@ImportResource({"jtc1.xml","jtc2.xml"})
public class JTCAppConfig1 {
	
	@Bean("hello")
	public Hello createHello(A ao, B bo) {
		System.out.println("This is Hello bean in config2");
		Hello h1= new Hello(ao,bo);
		
		return h1; 
	}
	
	@Bean("hai")
	public Hai createHai(A ao, B bo) {
		System.out.println("This is Hai bean in config3");
		Hai hai= new Hai();
		hai.setAobj(ao);
		hai.setBobj(bo);
		
		return hai; 
	}

}
