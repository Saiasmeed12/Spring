package com.spring.springapp02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
       Laptop lp=(Laptop) context.getBean("lp1");
       
        System.out.println(lp.getBrand());
        System.out.println(lp.getModel());
		System.out.println(lp.getColor());
		System.out.println(lp.getPrice ());
		
        
    }
}
