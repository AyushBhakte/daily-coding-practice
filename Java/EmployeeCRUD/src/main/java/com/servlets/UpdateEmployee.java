package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UpdateEmployee
 */
public class UpdateEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection conn;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		ServletContext context = config.getServletContext();
		String dbDriver = context.getInitParameter("dbDriver");
		String dbUrl = context.getInitParameter("dbUrl");
		String dbUser = context.getInitParameter("dbUser");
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
		out.println("<html><body>");
	
		try {
			int id=Integer.parseInt(request.getParameter("id"));
			double salary=Double.parseDouble(request.getParameter("salary"));
				
		PreparedStatement pstmt = conn.prepareStatement
				("update employee set salary=? where id=?");
		pstmt.setDouble(1, salary);
		pstmt.setInt(2, id);

		int row = pstmt.executeUpdate();
		pstmt.close();
		if(row>0) {
			out.println("<h2 style = 'color:green'>Salary Updated Successfully</h2>");
				out.println("<script>");
			    out.println("setTimeout(function(){");
			    out.println("window.location='index.html';");
			    out.println("},2000);");
			    out.println("</script>");

		
		}
		else
		{
			out.println("<h2 style = 'color:orange'>Employee Not Found </h2>");
			
		}
		}
		catch(SQLException e) {
			out.println("<h2 style = 'color:red'>"+e.getMessage()+"</h2>");
		
		}
		out.println("</body></html>");

	 		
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


