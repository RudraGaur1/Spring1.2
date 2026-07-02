package com.rudra.Registrationformmodel;

public class User {
	
	private int id;
	private String name;
	private String email;
	private long phone_no;
	private String address;
	private String password;
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id=id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmai(String email) {
		this.email=email;
	}
	
	
	public long getPhone_no() {
		return phone_no;
	}
	public void setPhone_no(long phone_no) {
		this.phone_no=phone_no;
	}
	
	public String getAddress() {
		return address;
	}
	
	public void setAddress(String address) {
		this.address=address;
	}
	
	public String getPassword() {
		return password;
	}
	public void SetPassword(String password) {
		this.password=password;
	}
	 

}
