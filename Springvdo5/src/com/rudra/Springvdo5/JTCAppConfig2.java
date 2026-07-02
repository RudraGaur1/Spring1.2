package com.rudra.Springvdo5;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;


@Configuration
public class JTCAppConfig2 {        
	
	
	@Bean("hello")
	public Hello createHello(A ao, B bo) {
		System.out.println("This is Hello bean in config2");
		Hello h1= new Hello(ao,bo);
		
		return h1; 
	}

}
