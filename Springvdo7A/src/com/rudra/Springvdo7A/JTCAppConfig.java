package com.rudra.Springvdo7A;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.context.annotation.Bean;


@Configuration
public class JTCAppConfig {
	@Bean("hai")  
	public Hai createHai() {
		Hai hai= new Hai();
		return hai;
	}
	
	@Bean(name="hello", autowire=Autowire.BY_NAME)
	public Hello createHello() {
		Hello h1=new Hello();
		 
		return h1;
	}  

}
