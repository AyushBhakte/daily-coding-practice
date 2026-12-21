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
 * Servlet implementation class DeleteEmployee
 */
public class DeleteEmployee extends HttpServlet {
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
		int id=Integer.parseInt(request.getParameter("id"));
		out.println("<html><body>");	
		try {
		PreparedStatement pstmt = conn.prepareStatement
				("delete from employee where id=?");
		
		pstmt.setInt(1, id);

		int row = pstmt.executeUpdate();
		if(row>0) {
		    out.println("<html><body>");
		    out.println("<h2 style='color:green'>Employee Deleted Successfully</h2>");

		    out.println("<script>");
		    out.println("setTimeout(function(){");
		    out.println("window.location='index.html';");
		    out.println("},2000);");
		    out.println("</script>");

		    out.println("</body></html>");
		}
		else
		{
			out.println("<h2 style = 'color:orange'>Employee Not Saved </h2>");
			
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
				e.printStackTrace();

			}

		}
		
}

