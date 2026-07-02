package com.rudra.Springvdo9;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;


@Configuration
public class JTCAppConfig {
	
	@Bean("a1")
		public A createA() {
			A a1=new A();
			return a1;
			
		}
		
	
	
/*
	@Bean("b11")
	//@Lazy
	public B createB() {
		B b1= new B();
		System.out.println("Loading b bean ");
		return b1;
	}
	*/
	@Bean("cdao")
	public CustomerDAO createCustomerDAO() {
		CustomerDAO cdao= new CustomerDAOmpl();
		System.out.println("Loading cdao bean");
		return cdao;
	}  
	
	@Bean(name="hello",autowire=Autowire.BY_NAME) 
	//@Lazy
	public Hello createHello() {
		Hello h1=new Hello();
		//h1.setA1(createB());
		//h1.setCdao(cdao);
		return h1;
	}
	

}
