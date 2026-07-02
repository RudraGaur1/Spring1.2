package com.rudra.practice7a;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowire;


@Configuration
public class JTCAppConfig {
	@Bean("hai")
	public Hai createHai() {
		Hai hai=new Hai();
		return hai;
	}
	
	
	@Bean(name="hello", autowire=Autowire.BY_NAME)
	public Hello createHello() {
		Hello h2= new Hello();
		
		return h2;
	}

}
