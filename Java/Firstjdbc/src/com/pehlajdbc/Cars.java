package com.pehlajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class Cars {

	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
	String url = "jdbc:mysql://localhost:3306/cars";
	String user = "root";
	String password="root";
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection connection = DriverManager.getConnection(url,user,password);
	
	Statement stmt = connection.createStatement();	
//	int row2 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (2,'Fortuner','Toyota','White','SUV',5000000)"
//		);
//
//		int row3 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (3,'Defender','Land Rover','Black','SUV',80000000)"
//		);
//
//		int row4 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (4,'Polo GT','Volkswagen','Red','Hatchback',2000000)"
//		);
//
//		int row5 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (5,'Challenger','Dodge','Matt Black','Sedan',1000000)"
//		);
//
//		int row6 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (6,'Creta','Hyundai','White','SUV',2500000)"
//		);
//
//		int row7 = stmt.executeUpdate(
//		    "INSERT INTO cars_tables VALUES (7,'Safari','Tata','Black','SUV',3000000)"
//		);
//	
	ResultSet rs = stmt.executeQuery("select * from cars_tables");
	System.out.println("Cars Table Data");
	
	while(rs.next())
	{
		System.out.print(rs.getInt(1)+" ");
		System.out.print(rs.getString(2)+" ");
		System.out.print(rs.getString(3)+" ");
		System.out.print(rs.getString(4)+" ");
		System.out.print(rs.getString(5)+" ");
	//	System.out.print(rs.getInt(6));
		
		System.out.println();
	}
	
	stmt.close();
	connection.close();
	}
}
