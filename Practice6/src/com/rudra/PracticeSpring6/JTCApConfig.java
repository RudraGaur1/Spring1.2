package com.rudra.PracticeSpring6;


import java.util.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;

@Configuration

public class JTCApConfig {

	@Bean("myemails")
	public List<String>getEmails(){
		System.out.println("Get Emails");
		List<String> email= new ArrayList<>();
		email.add("aa@gmail.com");
		email.add("ab@gmail.com");
		email.add("ac@gmail.com");
		email.add("ad@gmail.com");
		email.add("ae@gmail.com");
		
		return email;
	}
	
	
	@Bean("myphones")
	
	public Set<Integer>getPhones(){
		
		System.out.println("Get Phones");
		Set<Integer> phns = new TreeSet<>();
		phns.add(555588);
		phns.add(666885);
		phns.add(555887);
		phns.add(555447);
		phns.add(555827);
		
		
		return phns;
		
	}
	
	
	@Bean("myrefs")
	public Map<String, Integer>getRefs(){
		System.out.println("Get References");
		Map<String, Integer> refs= new TreeMap<>();
		refs.put("Add",123);
		refs.put("B",234);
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
	public List<Account>getAccount(){
		List<Account> acc = new ArrayList<>();
		Account acc1 = new Account(101, "S", 225566);
		Account acc2 = new Account(102, "B", 225866);
		Account acc3 = new Account(103, "S", 229566);
		Account acc4 = new Account(104, "D", 225466);
		Account acc5 = new Account(105, "T", 224566);
		
		acc.add(acc1);
		acc.add(acc2);
		acc.add(acc3);
		acc.add(acc4);
		acc.add(acc5);
		return acc;
	}
	
	
	@Bean("mycust")
		public Customer createCustomer(@Qualifier("myemails") List<String> emails, @Qualifier("myphones") Set<Integer> myphones, @Qualifier("myrefs") Map<String,Integer> refs, @Qualifier("myprops") Properties myprops, @Qualifier("myadd") Address myadd, @Qualifier("myacc") List<Account>myacc) {
			Customer cust = new Customer(101,"Rudra","sp@gmail.com", 2222222);
			cust.setEmails(emails);
			cust.setPhones(myphones);
			cust.setRefs(refs);
			cust.setMyprops(myprops);
			cust.setAddress(myadd);
			cust.setAccounts(myacc);
			return cust;
	
	
	
	}
	
	
	
}
