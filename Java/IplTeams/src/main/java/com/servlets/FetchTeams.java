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
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FetchTeams
 */

public class FetchTeams extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Connection conn;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {

		super.init(config);

		String dbDriver = getServletContext().getInitParameter("dbDriver");
		String dbUrl = getServletContext().getInitParameter("dbUrl");
		String dbUser = getServletContext().getInitParameter("dbUser");
		String dbPass = getServletContext().getInitParameter("dbPass");

		try {
			Class.forName(dbDriver);
			this.conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);
			System.out.println("Database Connected Successfully...");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("select * from ipl");
			
			out.println("<html><body>");
			out.println("<h1>List of All Teams</h1>");
			out.println("<table border=2><thead>");
			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Team Name</th>");
			out.println("<th>Trophies</th>");
			out.println("<th>Best Player</th>");

			out.println("</tr>");
			out.println("</thead>");
			out.println("<tbody>");

			while (rs.next()) {

				out.println("<tr>");
				out.println("<td>" + rs.getInt("id") + "</td>");
				out.println("<td>" + rs.getString("tname") + "</td>");
				out.println("<td>" + rs.getInt("trophies") + "</td>");
				out.println("<td>" + rs.getString("best_player") + "</td>");
				out.println("</tr>");
			}

			out.println("</tbody>");
			out.println("</table>");
			rs.close();
			stmt.close();
			out.println("</body></html>");

		} catch (SQLException e) {
			out.println("<html><body>");
			out.println("<h2>Error occured </h2>");
			out.println("<p style='color:red;'>" + e.getMessage() + "</p>");
			out.println("</body></html>");
		}

	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		try {
			if (conn != null) {
				conn.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
