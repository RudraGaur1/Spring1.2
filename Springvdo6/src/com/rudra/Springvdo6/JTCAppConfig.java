package com.rudra.Springvdo6;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JTCAppConfig {
	
	@Bean("myemails")
	public List<String>getEmails(){
		System.out.println("Get Emails");
		List<String> email= new ArrayList<>();
		email.add("aa@gmail");
		email.add("bb@gmail");
		email.add("cc@gmail");
		email.add("dd@gmail");
		email.add("ee@gmail");
		
		return email;
		}
	@Bean("myphones")
	public Set<Integer> getPhones(){
		System.out.println("GetPhones");
		
		Set<Integer> phns= new TreeSet<>();
		phns.add(225566);
		phns.add(555566);
		phns.add(778877);
		phns.add(225566);
		
		return phns;
	}
	
	@Bean("myrefs")
	public Map<String, Integer>getRefs(){
		Map<String,Integer> refs = new TreeMap<>();
		refs.put("Add",123);
		refs.put("B",456);
		refs.put("C",789);
		refs.put("D",147);
		refs.put("E",9958);
		return refs;
		
	}
	
	@Bean("myprops")
	public Properties gerProps() {
		Properties props=new Properties();
		props.put("A",123);
		props.put("B",345);
		props.put("C",256);
		props.put("D",258);
		props.put("E",698);
		return props;
	}
	
	@Bean("myadd")
	public Address getAdd() {
		Address add=new Address();
		add.setStreet("Sector 2");
		add.setCity("Noida");
		add.setState("UP");
		
		return add;
		
	}
	

	@Bean("myacc") 
	public List<Account> getAccount(){
		List<Account> acc = new ArrayList();
		Account acc1=new Account(101,"S", 256580);
		Account acc2 = new Account(102,"C", 21555);
		Account acc3 = new Account(103,"D", 256548);
		Account acc4 = new Account(104,"S",36987);
		Account acc5 = new Account(105,"J", 987582);
		acc.add(acc1);
		acc.add(acc2);
		acc.add(acc3);
		acc.add(acc4);
		acc.add(acc5);
		return acc;
	}
	
	@Bean("mycust")
	public Customer createCustomer(@Qualifier("myemails") List<String> emails, @Qualifier("myphones") Set<Integer> myphones, @Qualifier("refs") Map<String,Integer> refs, @Qualifier("myprops") Properties myprops, @Qualifier("myadd") Address myadd, @Qualifier("myacc") List<Account>myacc) {
		
		Customer cust= new Customer(101,"Som", "sp@gmail.com", 1589584);
		cust.setEmails(emails);
		cust.setPhones(myphones);
		cust.setRefs(refs);
		cust.setMyprops(myprops);
		cust.setAddress(myadd);
		cust.setAccounts(myacc);
		return cust;
		
		
	}
}
