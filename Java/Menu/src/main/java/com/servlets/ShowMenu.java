package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ShowMenu
 */
public class ShowMenu extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private Connection conn;
	
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	
	
	public void init(ServletConfig config) throws ServletException {
		
		String dbDriver = config.getInitParameter("dbDriver"); 
		String dbUrl = config.getInitParameter("dbUrl"); 
		String dbUser = config.getInitParameter("dbUser"); 
		String dbPass = config.getInitParameter("dbPass");
		
		try {
			Class.forName(dbDriver);
			this.conn = DriverManager.getConnection(dbUrl,dbUser,dbPass);
			System.out.println("Database Connected Successfully...");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		try {
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("select*from menu");
			out.println("<html><body>");
			out.println("<h1>List of All Dishes</h1>");
			out.println("<table><thead>");
			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Dish Name</th>");
			out.println("<th>Price</th>");
			out.println("<th>Description</th>");
			out.println("</tr>");
			out.println("</thead>");
			out.println("<tbody>");
			
			while(rs.next()){
				
				out.println("<tr>");
				out.println("<td>"+rs.getInt(1)+"</td>");
				out.println("<td>"+rs.getString(2)+"</td>");
				out.println("<td>"+rs.getInt(3)+"</td>");
				out.println("<td>"+rs.getString(4)+"</td>");
				out.println("</tr>");
			}
			
			rs.close();
			stmt.close();
			
			out.println("</tbody></table>");
			out.println("</body></html>");


		} catch (SQLException e) {

			out.println("<html><body>");
			out.println("<h2> Error Occured</h2>");
			out.println("<p style='color:red;'>"+e.getMessage()+"</p>");
			out.println("</body></html>");

		}
		
	}

	
	
	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}}

}
