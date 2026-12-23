package com.spring.springapp03;

public class Student {
	
	int id;
	String name;
	Address address;
	public Student(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
	
	void studentInfo() {
		System.out.println("Student ID: "+id);
		System.out.println("Student name: "+name);
		System.out.println("Student Address: "+address);
	}
	

}
