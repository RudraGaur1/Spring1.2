package com.rudra.Springvdo5B;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Bean;


@Configuration
@Import({JTCAppConfig2.class,JTCAppConfig3.class})
public class JTCAppConfig1 {
	
	@Bean("ao")
	public A createA() {
		
		A ao=new A();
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
