package com.rudra.Springvdolab37;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;  


@Configuration
public class JTCAppConfig {
	
	@Bean(name="myhai1")
	public Hai createHai(){
		Hai hai = new Hai();
		hai.setMsg("This is Hai Bean1");
		return hai;
		
	}
	
	@Bean(name="myhai2")
	public Hai createHai2(){
		Hai hai=new Hai();
		hai.setMsg("This is Hai Bean2");
		return hai;
	}
	
	@Bean(name="hello")
	public Hello createHello() {
		return new Hello();
	}
	

}
