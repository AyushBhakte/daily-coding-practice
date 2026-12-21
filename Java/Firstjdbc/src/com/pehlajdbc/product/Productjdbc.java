package com.pehlajdbc.product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Productjdbc {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String url = "jdbc:mysql://localhost:3306/productdb";
        String user = "root";
        String password = "root";

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection connection = DriverManager.getConnection(url, user, password);

        Statement stmt = connection.createStatement();

        Products p1 = new Products(1, "5 Star", "cadbury", "Eat 5 star do nothing");
        Products p2 = new Products(2, "Dark Fantasy", "sunfeast", "Too dark too delicious");
        Products p3 = new Products(3, "Ghadi", "nirma", "Pehla istamal kare fir vishwas kare");
        Products p4 = new Products(4, "Parle-G", "parle", "G-mane genius");
        Products p5 = new Products(5, "Hide and Seek", "parle", "Tasty itna ke dil aa jaye");

        int row1 = stmt.executeUpdate("insert into product values(" + p1.getId() 
        + ",'" + p1.getName() + "','" + p1.getBrand() + "','" + p1.getTagline() + "')");

        int row2 = stmt.executeUpdate("insert into product values(" + p2.getId() 
        + ",'" + p2.getName() + "','" + p2.getBrand() + "','" + p2.getTagline() + "')");

        int row3 = stmt.executeUpdate("insert into product values(" + p3.getId() 
        + ",'" + p3.getName() + "','" + p3.getBrand() + "','" + p3.getTagline() + "')");

        int row4 = stmt.executeUpdate("insert into product values(" + p4.getId() 
        + ",'" + p4.getName() + "','" + p4.getBrand() + "','" + p4.getTagline() + "')");

        int row5 = stmt.executeUpdate("insert into product values(" + p5.getId() 
        + ",'" + p5.getName() + "','" + p5.getBrand() + "','" + p5.getTagline() + "')");

        System.out.println((row1 + row2 + row3 + row4 + row5) + " rows inserted successfully");

        ResultSet rs = stmt.executeQuery("select * from product");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getString(3) + " " +
                    rs.getString(4));
        }

        rs.close();
        stmt.close();
        connection.close();
    }
}