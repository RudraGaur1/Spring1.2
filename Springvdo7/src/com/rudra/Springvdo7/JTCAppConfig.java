package com.rudra.Springvdo7;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;


@Configuration
public class JTCAppConfig {
	@Bean("hai")  
	public Hai createHai() {
		Hai hai = new Hai();
		return hai;
	}
	
	@Bean("hello")
	public Hello createHello(Hai hai) { 
		Hello h1 = new Hello();
		h1.setHai(hai);
		return h1;
	}

}
