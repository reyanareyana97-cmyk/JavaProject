package SingletonPrototype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = 
		        new AnnotationConfigApplicationContext(Config.class);

		Product p1 = context.getBean(Product.class);
		Product p2 = context.getBean(Product.class);

		p1.setId(10); 
		p1.setName("Jeeva");
		System.out.println(p1);
		//System.out.println(p2);
		

	}

}
