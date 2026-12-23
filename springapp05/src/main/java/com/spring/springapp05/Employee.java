package com.spring.springapp05;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;



@Component  
public class Employee {
	
	@Value("Brock")
	private String ename;
	@Value("101")
	private int eid;
	
	@Autowired
	Address address;
	
	void getEmployeeInfo() {
		System.out.println("Employee Info Called");
		System.out.println("Employee Name:-" +ename);
		System.out.println("Employee ID:- "+eid);
		address.getAddress();
	}
	
	}


