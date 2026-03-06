package PrimaryQualifier;
import org.springframework.stereotype.Component;

import org.springframework.context.annotation.Primary;


@Component
@Primary
public class PetroelEnginetest implements Interfacetest {

	public void Start() { 

		System.out.println("petroel engine is started...........");
	}

}
