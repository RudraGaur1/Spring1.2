package com.rudra.Springvdo1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class JTCAppConfig {
	
	
	@Bean("AO")						 // Naming the Bean and if we don't name it then by default name will be Create A in below example
	// @Scope("Prototype")				
	public A createA(){				// we are creating and Initializing A Object by creating A method
		A ao= new A(); 				// to do this there should be a constructor A in class A here we are using default constructor in this line     
		     	
		ao.setA(99);  
		ao.setMsg("Hello A");
		
		return ao;
	
	}
	
	
	
	@Bean
	public B createB(){								// we are creating and Initilizing B Object
		B bo= new B(9090, "Hello B"); 				// we cannot use the setters here as we are using constructor in B
		return bo;
	
	}
	
	
	
	@Bean
	public Hello createHello(A ao, B bo) {			//We have specified the method with 2 parameters for Aobj and Bobj  
		
		Hello h = new Hello(bo);
		h.setAobj(ao);
		System.out.println("THis is create Hello");
		return h;
	} 
	

}
