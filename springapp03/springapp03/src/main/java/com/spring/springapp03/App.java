package com.spring.springapp03;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
       
    	ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
    	
    	Student s =(Student)context.getBean("st1");
    	
    	s.studentInfo();
    	
      
    }
}
