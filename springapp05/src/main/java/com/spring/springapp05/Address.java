package com.spring.springapp05;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {

	@Value("chennai")
	String city;
	
	void getAddress() {
		System.out.println("Address method called");
		System.out.println("City:- "+city);
	}
}
