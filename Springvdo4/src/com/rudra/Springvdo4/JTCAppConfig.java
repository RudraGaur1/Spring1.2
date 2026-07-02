package com.rudra.Springvdo4;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.Lazy;


@Configuration


public class JTCAppConfig {
	
	@Bean
	//@Scope("prototype")
	//@Lazy(true)
	public Hello createHello() {				//because we cannot make the object of Hello here due to private constructor we are accessing the static method(getter method)
		//Hello hh=new Hello();
		Hello h1= Hello.getHello();
		return h1;
	}
	
	
	@Bean
	@Scope("prototype")						// prototype has lazy loading by default and prototype will load whenever we access the method.
	@Lazy(false)
	public Hai createHai() {				//because we cannot make the object of Hello here due to private constructor we are accessing the static method(getter method)
		Hai h2= new Hai();
		return h2;
	}
	
	
	@Bean
	public Runtime createRuntime() {				//because we cannot make the object of Hello here due to private constructor we are accessing the static method(getter method)
		Runtime rt = Runtime.getRuntime();
		return rt;
	}

}
