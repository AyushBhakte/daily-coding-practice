package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * Servlet implementation class LoginServlet
 */

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection conn;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		ServletContext context = config.getServletContext();
		String dbDriver = context.getInitParameter("dbDriver");
		String dbUser = context.getInitParameter("dbUser");
		String dbUrl = context.getInitParameter("dbUrl");
		String dbPass = context.getInitParameter("dbPass");
	
		try {
			Class.forName(dbDriver);
			this.conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		
		String uname = request.getParameter("uname");
		String pass = request.getParameter("pass");
		
		try {
			PreparedStatement ps = conn.prepareStatement(
					"SELECT * FROM registration WHERE username=? AND pass=?");

					ps.setString(1, uname);
					ps.setString(2, pass);

					ResultSet rs = ps.executeQuery();
		if(rs.next())
		{
		    rs.close();
		    ps.close();
		    
			RequestDispatcher rd =	request.getRequestDispatcher("about");
			rd.forward(request, response);
		
		}
		else {
		    rs.close();
		    ps.close();
			
			out.println("<html><body>");
			out.println("<h2 style='color:red'>Invalid Credentials</h2>");
			out.println("</body></html>");
			RequestDispatcher rd = request.getRequestDispatcher("index.html");
			rd.include(request, response);
		
			
		}
		} catch (SQLException e) {
			out.println("<html><body>");
			out.println("<h2 style='color:red'>Error Ocurred </h2>");
			out.println("<p style='color:red'>"+e.getMessage()+ "</p>");	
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
