package PrimaryQualifier;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DieselEngineTest implements Interfacetest {

	public void Start() {

		System.out.println("diesel engine is started.............");
	}

} 
