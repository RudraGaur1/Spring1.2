package com.rudra.Springvdo5C;

public class Hai {
	
	
	A aobj;
	B bobj;
	
	public A getAobj() {
		System.out.println("Hello aobj");
		return aobj;
	}
	
	public void setAobj(A aobj) {
		this.aobj = aobj;
	}
	
	public B getBobj() {
		System.out.println("Hello Bobj");
		return bobj;
	}
	
	public void setBobj(B bobj) {
		this.bobj=bobj;
	}
	
	void showHai() {
		System.out.println("ShowHai in Hai ");
		aobj.showA();
		bobj.showB();
	}

}
