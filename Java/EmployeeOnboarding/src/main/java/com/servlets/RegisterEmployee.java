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
 * Servlet implementation class RegisterEmployee
 */
public class RegisterEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		String name= request.getParameter("ename");
		String department= request.getParameter("empDept");
		String role= request.getParameter("role");
		String location= request.getParameter("loc");
		
		Cookie cName = new Cookie("emp_name",name.replace(" ", "_"));
		Cookie cDept = new Cookie("emp_dept",department.replace(" ", "_"));
		Cookie cRole = new Cookie("emp_role",role.replace(" ", "_"));
		Cookie cLocation = new Cookie("emp_location",location.replace(" ", "_"));
		
		int maxAge = 60 * 60 * 24 * 7;
		cName.setMaxAge(maxAge);
		cDept.setMaxAge(maxAge);
		cRole.setMaxAge(maxAge);
		cLocation.setMaxAge(maxAge);

		response.addCookie(cName);
		response.addCookie(cDept);
		response.addCookie(cRole);
		response.addCookie(cLocation);
		
		out.println("<html><body>");
		out.println("<h2 style='font-family:cursive; color:blue'>Employee Registered Successfully</h2>");
		out.println("<p><mark>Employee details have been saved<mark></p>");
		out.println("<button><a href='show-id'>View Id Card</a></button>");
		out.println("</body></html>");
		
	}

}
