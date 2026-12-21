package com.pehlajdbc.batchprocessing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Games {

	public static void main(String[] args) throws Exception {
		
		String user="root";
		String pass="root";
		String url = "jdbc:mysql://localhost:3306/gamedb";

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url,pass,user);
		try 
		{
		Statement statement = connection.createStatement();
		statement.addBatch("insert into games"
		+ "(name,type,tea_size,mode)values('Pub-G','Mobile',4,'online')");
		
		statement.addBatch("insert into games"
				+ "(name,type,tea_size,mode)values('STA-V','Mobile',1,'online')");
				
		statement.addBatch("insert into games"
				+ "(name,type,tea_size,mode)values('God of war','Play station',1,'online')");
				
		statement.addBatch("insert into games"
				+ "(name,type,tea_size,mode)values('Call of Duty','Mobile',4,'online')");
		
		int[] rows = statement.executeBatch();
		System.out.println(rows.length+"rows inserted");
		}
		catch(Exception e) {
			e.printStackTrace();
			connection.rollback();

			}
		finally {
			//statement.close();
			connection.close();
		}		
//		PreparedStatement pstmt = connection.prepareStatement
//		("insert into games"+"(name,type,tea_size,mode)values(?,?,?,?)");
//		pstmt.setString(1,"Pub-G");
//		pstmt.setString(2, "Moblie Game");
//		pstmt.setInt(3, 4);
//		pstmt.setString(4, "Online");
//		pstmt.addBatch();
//	
//		pstmt.setString(1,"Call of Duty");
//		pstmt.setString(2, "Moblie Game");
//		pstmt.setInt(3, 4);
//		pstmt.setString(4, "Online");
//		pstmt.addBatch();
//	
//		pstmt.setString(1,"GTA-V");
//		pstmt.setString(2, "PC Game");
//		pstmt.setInt(3, 4);
//		pstmt.setString(4, "Online");
//		pstmt.addBatch();
//		
//		pstmt.setString(1,"God of War");
//		pstmt.setString(2, "Play Station");
//		pstmt.setInt(3, 1);
//		pstmt.setString(4, "Online");
//		pstmt.addBatch();
//	
//		int[] rows = pstmt.executeBatch();
//		System.out.println(rows.length+"record inserted");
//	
//		pstmt.close();
//		connection.close();
	
		
	}
}
