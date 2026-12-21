package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * Servlet implementation class RegisterServlet
 */

public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection conn;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		
		ServletContext context = getServletContext();

		String dbDriver = context.getInitParameter("dbDriver");
		String dbUser = context.getInitParameter("dbUser");
		String dbUrl = context.getInitParameter("dbUrl");
		String dbPass = context.getInitParameter("dbPass");
	
		try {
			Class.forName(dbDriver);
			this.conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);
		} catch (Exception e) {
			e.printStackTrace();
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

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String userName = request.getParameter("username");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
	
	PreparedStatement pstmt;
	try {
		pstmt = conn.prepareStatement("insert into registration(username,pass,email)values(?,?,?)");
		pstmt.setString(1, userName);
		pstmt.setString(2, password);
		pstmt.setString(3, email);
		int row = pstmt.executeUpdate();

		if(row>0)
		{
			 out.println("<h2 style='color:green'>Registration Successful!</h2>");
			RequestDispatcher rd = request.getRequestDispatcher("index.html");
			rd.forward(request, response);
		}
		else {
			out.println("<html><body>");
			out.println("<h2 style='color:red'>Data not saved please try again </h2>");
			out.println("</body></html>");
			
			RequestDispatcher rd = request.getRequestDispatcher("Registration.html");
			rd.include(request,response);
			
		}
	
	} catch (SQLException e) {
		out.println("<html><body>");
		out.println("<h2 style='color:red'>Error Ocurred </h2>");
		out.println("<p style='color:red'>"+e.getMessage()+ "</p>");
		
		out.println("</body></html>");
	
		
	}
		
	}

}
