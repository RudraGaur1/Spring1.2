package com.rudra.Springvdo12;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy; 


public class Hello implements InitializingBean,DisposableBean{
	@Autowired
	Hai hai;
	
	public Hello() {
		System.out.println("Default constructor in Hello");
	}
	
	@PostConstruct
	public void init() {
		System.out.println("init Method in Hello");
	}
	
	public void init1() {
		System.out.println("init1 Method in Hello");
	}
	
	
	@PreDestroy
	public void destroy() {
		System.out.println("Destroy in Hello");
		
	}
	
	public void destroy1() {
		System.out.println("Destroy1 in Hello");
		
	}
	
	
	void showHello() {
		System.out.println("ShowHello in Hello");
	}
	
	
	@Override
	public void afterPropertiesSet()throws Exception{
		System.out.println("AfterProperties Set in class Hello");
	}
	

}
