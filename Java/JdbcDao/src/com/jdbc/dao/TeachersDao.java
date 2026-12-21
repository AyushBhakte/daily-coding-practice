package com.jdbc.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.model.Teachers;

public class TeachersDao 
{
	Connection con;
	
	private Connection getConnection() 
	{
		String url = "jdbc:mysql://localhost:3306/cyber_success";
		String user = "root";
		String pass = "root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");	
			Connection con = 
					DriverManager.getConnection(url,user,pass);
			return con;
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public void saveTeacher(Teachers teacher)
	{
		Connection con = getConnection();
		try {
		PreparedStatement pstmt = 
				con.prepareStatement("insert into teacher(tname,subject,feedback)values(?,?,?)");
			pstmt.setString(1, teacher.getTname());
			pstmt.setString(2, teacher.getSubject());
			pstmt.setString(3, teacher.getFeedback());
			pstmt.executeUpdate();
			
			System.out.println("Record inserted Successfully");
		}catch(SQLException e) {
			e.printStackTrace();
		}
}
	public void updateTeacher(int id,String name)
	{
		Connection con = getConnection(); 
		try {
			PreparedStatement pstmt = 
					con.prepareStatement("update teacher set tname=? where id = ?");
			pstmt.setString(1, name);
			pstmt.setInt(2, id);
			pstmt.executeUpdate();
			
			System.out.println("Record Updated Successfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void deleteTeacher(int id)
	{
		Connection con = getConnection();
		
		try {
			PreparedStatement pstmt =
			pstmt = con.prepareStatement("delete from teacher where id = ?");
			pstmt.setInt(1, id);
			pstmt.executeUpdate();
			
			System.out.println("Record deleted Successfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}	
	public void findAllTeachers() {
	    Connection con = getConnection();

	    try {
	        Statement stmt = con.createStatement();
	        ResultSet rs = stmt.executeQuery("select * from teacher");

	        System.out.println("All Teachers");

	        while(rs.next()) {
	            System.out.println(
	                rs.getInt("id") + " " +
	                rs.getString("tname") + " " +
	                rs.getString("subject") + " " +
	                rs.getString("feedback")
	            );
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}		
}
