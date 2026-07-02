package com.rudra.Springvdolab36;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration

public class JTCAppConfig {
	
	@Bean("myhai")
	public Hai createHai() {
		Hai hai=new Hai();
		hai.setMsg("I'm hai Bean");
		return hai;
	}
	
	@Bean("myhello")
	public Hello createHello() {
		return new Hello();
	}

}
