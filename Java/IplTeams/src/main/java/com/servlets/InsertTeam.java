package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class InsertTeam
 */

public class InsertTeam extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection conn;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init() throws ServletException {

		ServletContext context = getServletContext();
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
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String teamName=request.getParameter("tname");
		Integer trophies = Integer.parseInt(request.getParameter("trophies"));
		String player = request.getParameter("player");		
		out.println("<html><body>");
	
		try {
		PreparedStatement pstmt = conn.prepareStatement
				("insert into ipl(tname,trophies,best_player)values(?,?,?)");
		pstmt.setString(1, teamName);
		pstmt.setInt(2, trophies);
		pstmt.setString(3, player);
		int row = pstmt.executeUpdate();
		if(row>0) {
			out.println("<h2 style = 'color:green'>Data Saved Successfully</h2>");
		}
		else
		{
			out.println("<h2 style = 'color:orange'>Data Not Saved </h2>");
			
		}
		out.println("</body></html>");
		}
		catch(SQLException e) {
			out.println("<html><body>");
			out.println("<h2 style = 'color:red'>Error occurred</h2>");
			out.println("<p style = 'color:red'>"+e.getMessage()+"</p>");
			out.println("</body></html>");			
		
		}
		}
		
		
	
	}


