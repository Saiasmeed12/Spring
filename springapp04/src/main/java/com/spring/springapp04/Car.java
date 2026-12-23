package com.spring.springapp04;

public class Car {

	Engine engine;

	public Car(Engine engine) {
		super();
		this.engine = engine;
	}
	
	void drive(){
		System.out.println("drive method called");
		engine.start();
	}

}
