package com.rudra.Springvdo11;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JTCAppConfig {
	
	 	@Bean(name="myao")
	 	//@Bean(name="yourhai")		// of the bean name does not matches it will give an error
	    public A creatA(){
	        A a1 = new A();
	        a1.setMsg("A....\n");
	        return a1;
	    }
	 	
	 	@Bean(name="mybo")
	    public B creatB(){
	        B b1 = new B("B..........\n");
	        
	        return b1;
	    }
	    
	    
	    @Bean(name="hello")
	    public Hello creatHello(){
	        return new Hello(); 
	    }


}
 