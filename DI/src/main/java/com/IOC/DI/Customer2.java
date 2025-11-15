package com.IOC.DI;

import org.springframework.stereotype.Component;

@Component
public class Customer2 {
	private int id;
	private String cname;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("Customer 2 object was generated");
		
	}
	
	
	

}
