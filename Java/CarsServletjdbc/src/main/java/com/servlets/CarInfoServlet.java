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
 * Servlet implementation class CarInfoServlet
 */
public class CarInfoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Connection conn;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		String dbDriver = config.getInitParameter("dbDriver");
		String url = config.getInitParameter("dbUrl");
		String user = config.getInitParameter("dbUser");
		String pass = config.getInitParameter("dbPass");

		try {
			Class.forName(dbDriver);
			this.conn = DriverManager.getConnection(url,user,pass);
			} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String carName = request.getParameter("cname");
		String color = request.getParameter("color");
		String carType = request.getParameter("type");
	try {	
		PreparedStatement pstmt= conn.prepareStatement("insert into cars_table "
				+"(carName,color,carType) values(?,?,?)");
		
		pstmt.setString(1,carName);
		pstmt.setString(2,color);
		pstmt.setString(3,carType);
		int row = pstmt.executeUpdate();
		
		out.println("<html><body>");
		if(row>0)
		{
			out.println("<h2 style='color:green;'>Data Saved Successfully </h2>");
		}
		else {
			out.println("<h2 style='color:orange;'>Data Saved Successfully </h2>");
		}
		out.println("</html></body>");
	}catch(SQLException e)
	{
		out.println("<html><body>");
		out.println("<h2 style='color:red;'>Error Occured </h2>");
		out.println("<p>"+ e.getMessage()+"</p>");
		out.println("</html></body>");
		}
	}
		

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		
		try {
			conn.close();
			System.out.println("-------DB Connection closed successfully--------");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
