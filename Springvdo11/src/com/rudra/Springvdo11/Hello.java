package com.rudra.Springvdo11;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Hello {

    A aobj;
    B bobj;
    
    @Autowired(required=true) //this is for BY_TYPE Annotation
    public void setAobj(A obj) {
    	System.out.println("Set A aobj in Hello");
    	this.aobj=aobj;
    }
    
    @Autowired(required=true) //this is for BY_TYPE Annotation
    public void setBobj(B bobj) {
    	System.out.println("Set B bobj in Hello");
    	this.bobj=bobj;
    }
    
    
    
    void showHello(){
        System.out.println("Show in Hello");
        System.out.println(aobj);
        System.out.println(bobj);
    }

}
