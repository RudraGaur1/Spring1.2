package com.rudra.Springvdo6Pra;


public class Address{
    private String street;
    private String city;
    private String state;


    public String getStreet(){
        return street;
    }

    public void setstreet(String street){
        this.street=street;
    }

    public String getcity(){
       return city; 
    }

    public void setcity(String city){
        this.city=city;
    }

    public String getstate(){
          return state;
    }

    public void setstate(String state){
        this.state=state;            
    }

    @Override
    public String toString(){ 
        return "Address [street= "+ street + "city = "+ city+ "State = "+ state +"]";
    }

}