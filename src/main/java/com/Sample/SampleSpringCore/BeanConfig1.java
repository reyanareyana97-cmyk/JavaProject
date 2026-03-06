package com.Sample.SampleSpringCore;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//Annotation based configuration....

@Configuration
@ComponentScan(basePackages="com.Sample.SampleSpringCore")

public class BeanConfig1 {
	
	
	public A1 getA1() {
		return new A1();
	}
	

	public B1 getB1() {
		return new B1();
	}

}
