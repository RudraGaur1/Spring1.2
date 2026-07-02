package com.rudra.Springvdo5;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;


@Configuration
public class JTCAppConfig1 {
	
	@Bean("ao")
	public A createA() {					// createA is just a method name it can be anything
		
		A ao=new A();						// through default constructor of A we are creating object of A
		System.out.println("This is A bean in config1");
		ao.setA(112);
		ao.setMsg("A bean");
		return ao;
	}
	
	@Bean("bo")
	public B createB() {
		System.out.println("This is B bean in config1");
		B bo = new B(104, "Hello B");
		return bo;
	}
}
