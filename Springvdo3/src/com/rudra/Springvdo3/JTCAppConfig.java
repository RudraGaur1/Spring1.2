package com.rudra.Springvdo3;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration
public class JTCAppConfig {
	
	@Bean("hello")
	@Scope("prototype")
	@Lazy(true)
	public Hello createHello() {
		
		System.out.println("Create Hello");
		return new Hello();
	}
	
	
	@Bean("hai")
	public Hai createHai() {
		
		System.out.println("Create Hai");
		return new Hai();
		
	}
}
