package com.rudra.Springvdo12;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JTCAppConfig {
	@Bean(name="myhai")
	public Hai createHai() {
		Hai hai=new Hai();
		hai.setMsg("Hai Bean");
		return hai;
	}
	
	
	@Bean(name="myHello",initMethod="init1",destroyMethod="destroy1")
	public Hello createHello(){
		return new Hello();
	}

}
