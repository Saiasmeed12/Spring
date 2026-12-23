package com.spring.springapp04;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	
	
	@Bean(name="e1")
	Engine getEngine() {
		return new Engine();
	}
	
	@Bean(name="c1")
	Car createCar() {
		return new Car(getEngine());
	}

}
