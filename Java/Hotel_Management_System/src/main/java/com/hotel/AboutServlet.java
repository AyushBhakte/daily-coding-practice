package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AboutServlet
 */
public class AboutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection conn;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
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
		String user = request.getParameter("uname");
		out.println("<html><body>");
		out.println("<h1>Welcome to Sandeep Hotel</h1>");
		out.println("<p>Logged in User : "+user+"</p>");
		out.println("</body></html>");
	}

}
