package PrimaryQualifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Connectionclass {
	@Autowired
	@Qualifier("dieselEngineTest")
	Interfacetest ob;
	
	public void run()
	{
		ob.Start();
	}
	
	public static void main(String[] args) {
		
}
}

