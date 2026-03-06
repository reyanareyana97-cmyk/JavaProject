package com.Sample.SampleSpringCore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
	
	//java configuration.....
	
	@Bean
	public A getA() {
		A ob=new A();
		ob.setObj(getB());
		return ob;
	}
	
	@Bean
	public B getB() {
		return new B();
	}

}
