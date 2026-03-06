package serAndDeserSQL;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

	static final String URL = "jdbc:mysql://localhost:3306/pro";
	static final String USERNAME = "root";
	static final String PASSWORD = "Reyu";

	public static Connection makeConnection() {

		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection(URL,USERNAME,PASSWORD);
		}
		catch(Exception e) {
			e.printStackTrace();
		}

		return connection;


	} 

	}
