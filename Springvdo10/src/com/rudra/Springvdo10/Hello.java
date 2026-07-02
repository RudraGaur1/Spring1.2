package com.rudra.Springvdo10;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Hello {

    @Autowired(required=true) // required=true/false (if false then in case bean is not found it will give null 
    						// in case of true if bean is not found then it will give error
    						//	well this is for BY_TYPE Annotation
    
    @Qualifier("myhai")		//this is for BY_NAME Annotation if bean with same name is not found then it will give an error
    Hai hai;
    
    
    
    void showHello(){
        System.out.println("Hello Bean");
        System.out.println(hai);
    }

}
