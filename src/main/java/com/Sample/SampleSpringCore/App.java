package com.Sample.SampleSpringCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.Sample.SampleSpringCore")
public class App 
{
public static void main(String[]args) {
		
		//java configuration.....
		
   ApplicationContext context=new AnnotationConfigApplicationContext(BeanConfig1.class);
   
   //constructor injection....
   
   //A1 obj=context.getBean(A1.class);
   //obj.add();
   
   
   //setter injection........
   
   A1 obj1=context.getBean(A1.class);
  obj1.add();
}
}
