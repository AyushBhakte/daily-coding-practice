package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewIdServlet
 */
public class ViewIdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	response.setContentType("text/html");
	PrintWriter out = response.getWriter();
		
	String name=null, dept=null, role=null, location=null;
	Cookie[] cookies = request.getCookies();
		if(cookies != null)
		{
			for(Cookie cookie:cookies) {
				if(cookie.getName().equals("emp_name")) {
					name = cookie.getValue().replace("_", " ");
				}
				if(cookie.getName().equals("emp_dept")) {
					dept = cookie.getValue().replace("_", " ");
				}
				if(cookie.getName().equals("emp_role")) {
					role = cookie.getValue().replace("_", " ");
				}
				if(cookie.getName().equals("emp_location")) {
					location = cookie.getValue().replace("_", " ");
				}
			}
		}
	out.println("<html><body>");
	
	if(name!=null) {
		out.println("<div style='border:2px solid'>");
		out.println("<h2>Id Card</h2>");
		out.println("<p><Strong>Name : <Strong>'"+name+"'</p>");
		out.println("<p><Strong>Department : <Strong>'"+dept+"'</p>");
		out.println("<p><Strong>Role : <Strong>'"+role+"'</p>");
		out.println("<p><Strong>Location : <Strong>'"+location+"'</p>");
		out.println("</div>");
		out.println("<buttton><a href='index.html'>"
				+ "Register another Employee</a></buttton>");
	}
	else {
		out.println("<h3 style='color:red'>No Employee Register</h3>");
		out.println("<buttton><a href='index.html'>"+"Register Again</a></buttton>");
	}
	}
}
