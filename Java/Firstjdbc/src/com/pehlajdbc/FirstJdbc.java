package com.pehlajdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class FirstJdbc {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url = "jdbc:mysql://localhost:3306/zoo";
		String user = "root";
		String password = "root";
		
		//step1 load the Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step2 open the connection
		Connection connection = DriverManager.getConnection(url,user,password);
		
		//step3 Create the Statement
		Statement statement = connection.createStatement();
	//	int row1 = statement.executeUpdate("insert into animals values
	//	(1,'Lion','male',10)");
		
		int row2 = statement.executeUpdate("insert into animals values "
				+ "(2,'Tiger','female',14)");
		int row3 = statement.executeUpdate("insert into animals values"
				+ " (3,'Monkey','male',20)");
		int row4 = statement.executeUpdate("insert into animals values"
				+ " (4,'Wolf','male',2)");
		int row5 = statement.executeUpdate("insert into animals values"
				+ " (5,'leopard','male',18)");
		
		System.out.println(row2+row3+row4+row5 + " Inserted Succesfully");
		
		//step 4 close the resources	
		statement.close();
		connection.close();
		
	}
}
