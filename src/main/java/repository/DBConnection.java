package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
//	public static void main(String []args) throws SQLException {
//		myConnection();
//		System.out.println("Connection Successful");
//	}
	
	public static Connection myConnection() throws ClassNotFoundException, SQLException{
		Connection con=null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/employee";
		String username="root";
		String password="1234";
		con=DriverManager.getConnection(url,username,password);
	
		}
		catch(SQLException e) {
			e.printStackTrace();
			throw e;
		}
		return con;
	}
	
}
