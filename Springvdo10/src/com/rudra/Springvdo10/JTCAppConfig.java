package com.rudra.Springvdo10;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JTCAppConfig {
	
	 	@Bean(name="myhai")
	 	//@Bean(name="yourhai")		// of the bean name does not matches it will give an error
	    public Hai creatHai(){
	        Hai hai = new Hai();
	        return hai;
	    }
	 	
	 	/*If the above bean is not available in this class then what will we do*/

	    @Bean(name="hello")
	    public Hello creatHello(){
	        return new Hello(); 
	    }


}
 