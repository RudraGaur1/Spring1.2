package com.rudra.Springvdo5B;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class JTCAppConfig3 {
	
	@Bean("hai")
	public Hai createHai(A ao, B bo) {
		System.out.println("This is Hai bean in config3");
		Hai hai= new Hai();
		hai.setAobj(ao);
		hai.setBobj(bo);
		
		return hai; 
	}

}
