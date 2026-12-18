package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestMobile {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		
		Mobile m =(Mobile)context.getBean("m1");
		
		System.out.println(m.getBrand());
		System.out.println(m.getModel());
		System.out.println(m.getPrice ());
		
	}

}
