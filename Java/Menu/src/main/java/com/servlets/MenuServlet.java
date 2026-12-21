package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MenuServlet
 */

public class MenuServlet extends HttpServlet {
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
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String item = request.getParameter("item");
		Integer price =  Integer.parseInt(request.getParameter("price"));
		String desc = request.getParameter("desc");
		
		try {
			PreparedStatement pstmt = conn.prepareStatement
					("insert into menu(item,price,description)values(?,?,?)");
			pstmt.setString(1, item);
			pstmt.setInt(2, price);
			pstmt.setString(3, desc);
			int row = pstmt.executeUpdate();
			
			out.println("<html><body>");
			if(row>0)
			{
				out.println("<h2 style='color:green;'>Data Saved Successfully</h2>");					
			}
		
			else {
				out.println("<h2 style='color:orange;'>Data Not Saved</h2>");
			}
			out.println("</body></html>");
			
		} catch (SQLException e) {
			out.println("<html><body>");
			out.println("<h2 style='color:red;'>Error Ocurred</h2>");					
			out.println("<p style='color:red;'>"+ e.getMessage()+"</p>");					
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
		}
	}


}
