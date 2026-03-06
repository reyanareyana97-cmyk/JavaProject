package PrimaryQualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Mainclass {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(ConfigTest.class);
		Connectionclass ref = context.getBean(Connectionclass.class);
		ref.run();

	}

}
