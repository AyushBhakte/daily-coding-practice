package com.pehlajdbc.transactionmangement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Transaction {
public static void main (String args[]) throws Exception
{
	String user="root";
	String pass="root";
	String url = "jdbc:mysql://localhost:3306/transaction";

	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection(url,pass,user);
	Statement stmt = con.createStatement();
	
	try {
	int row1 = stmt.executeUpdate("insert into tourist_places(name,state,country)"
			+"values('Sinhagad','Maharashtra','India')");
	
	int row2 = stmt.executeUpdate("insert into tourist_places(name,state,country)"
			+"values('Kokan','Maharashtra','India')");
	
	int row3 = stmt.executeUpdate("insert into tourist_places(name,state,country)"
			+"values('Ajanta Caves','Maharashtra','India')");
	
	int row4 = stmt.executeUpdate("insert into tourist_places(name,state,country)"
			+"values('Mysore','Karnataka','India')");
	
	int row5 = stmt.executeUpdate("insert into tourist_places(name,state,country)"
			+"values('Chikaldhara','Madhya Pradesh','India')");

	
	System.out.println((row1+row2+row3+row4+row5)+"rows inserted succesfully");						
	}catch(Exception e) {
		e.printStackTrace();
		con.rollback();

		}
	finally {
		stmt.close();
		con.close();
			}
}
}
