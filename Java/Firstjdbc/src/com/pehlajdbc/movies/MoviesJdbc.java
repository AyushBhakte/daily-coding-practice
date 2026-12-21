package com.pehlajdbc.movies;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class MoviesJdbc {

	public static void main(String[] args) throws Exception {
		
		 String url = "jdbc:mysql://localhost:3306/movies";
	        String user = "root";
	        String password = "root";

	        Class.forName("com.mysql.cj.jdbc.Driver");

	        Connection connection = DriverManager.getConnection(url, user, password);
	        //insertion
	       // PreparedStatement psmt = connection.prepareStatement("insert into movies_table" + 
	        //"(name,release_year,hero_name,heroine_name)values(?,?,?,?)");
//	        psmt.setString(1, "mai tera hero");
//	        psmt.setInt(2, 2013);
//	        psmt.setString(3, "varun Dhavan");
//	        psmt.setString(4, "Elina");
//	        int record1 = psmt.executeUpdate();
//	        
//	        System.out.println(record1+"record inserted");
//	        
	        
	        
	        
	        //updation
//	        PreparedStatement psmt = connection.prepareStatement("update movies_table set name = ? where id = ?");
//	        psmt.setString(1, "Bahubali");
//	        psmt.setInt(2, 3);
//	        psmt.setString(3, "varun Dhavan");
//	        psmt.setString(4, "Elina");
//	        int record1 = psmt.executeUpdate();
	        
//	        System.out.println(record1+"record inserted");
	        
	        //deletion
	        PreparedStatement psmt = connection.prepareStatement("delete from movies_table where id = ?");
	        psmt.setInt(1, 3);
	        int record1 = psmt.executeUpdate();
	        System.out.println(record1+"record inserted");
	        
	        
	        
//	        
//	        Statement stmt = connection.createStatement();
//
//          Movies m1 = new Movies(1,"Dhurandhar",2026,"Ranveer singh","Sara Arjun");
//	        int row1 = stmt.executeUpdate("insert into movies_table values(" + m1.getId() 
//	        + ",'" + m1.getName() + "','"+m1.getRealeaseYear()+"','" + m1.getHeroName() + "','" + m1.getHeroineName() + "')");
// 	
//	        //using Scanner Class
//	        Scanner sc = new Scanner(System.in);
//	        
//	        System.out.println("Enter moives name");
//	        String movieName = sc.nextLine();
//	        
//	        System.out.println("Enter realease year of movie");
//	        int realeaseYear = sc.nextInt();
//	        sc.nextLine();
//	        
//	        System.out.println("Enter name of Hero");
//	        String heroName = sc.nextLine();
//	        
//	        System.out.println("Enter name of Heroine");
//	        String heroineName = sc.nextLine();
//	        
//	        Movies m2 = new Movies();   
//	        m2.setId(2);
//	        m2.setName(movieName);
//	        m2.setRealeaseYear(realeaseYear);
//	        m2.setHeroName(heroName);
//	        m2.setHeroineName(heroineName);
//	       
//	        int row2 = stmt.executeUpdate("insert into movies_table values(" + m2.getId() 
//	        + ",'" + m2.getName() + "','"+m2.getRealeaseYear()+"','" + m2.getHeroName() + "','" + m2.getHeroineName() + "')");
//	        
//
//	        int row2 = stmt.executeUpdate("insert into movies_table(name,release_year,hero_name,heroine_name)"
//	        +"values('"+m2.getName()+"','"+m2.getRealeaseYear()+"','"+m2.getHeroName()+"','"+m2.getHeroineName()+"')");
//	        
	    //    System.out.println("Row inserted Successfully");
	}

}
