package com.Sample.SampleSpringCore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Annotation based configuration.....

@Component
public class A1 {
	@Autowired B1 obj;
	//@Autowired
	//public void setA1(B1 obj) {	
		//this.obj=obj;
		//System.out.println("setter method from setA1 class");
	//}
	//@Autowired
	//public A1(B1 obj) {
	//this.obj=obj;
	//}
	
	public void add() {
		obj.getConnection();
	}
	 

	

}
