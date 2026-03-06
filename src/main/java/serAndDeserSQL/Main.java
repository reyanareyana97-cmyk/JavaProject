package serAndDeserSQL;

import java.io.File;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;


public class Main {
	
	public static void main(String[] args) {
		
	
	 try (Connection con = DatabaseConnection.makeConnection();){

         

         String sql = "SELECT * FROM product";
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql);

         ArrayList<Product> list = new ArrayList<>();

         while (rs.next()) {

             Product p = new Product(
                     rs.getInt("id"),
                     rs.getString("name"),
                     rs.getDouble("price"),
                     rs.getString("category")
             );

             list.add(p);
         }

         ObjectMapper mapper = new ObjectMapper();
         mapper.writeValue(new File("C:\\Json\\productOutput.json"), list);

         System.out.println("JSON file created successfully!");

     }
     catch (Exception e) {
         e.printStackTrace();
     }
}

}
