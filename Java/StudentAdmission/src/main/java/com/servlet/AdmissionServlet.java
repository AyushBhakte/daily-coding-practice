package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AdmissionServlet
 */

public class AdmissionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
		
		String studentName = request.getParameter("sname");
		String batch = request.getParameter("batch");
		String subject = request.getParameter("subject");
		String [] electives = request.getParameterValues("elective");

		
		PrintWriter out = response.getWriter();
		
		out.println("<html>");
		out.println("<head>");
		out.println("<title>");
		out.println("Student Admission");
		out.println("</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h1>");
		out.println("Student Choosed Preferences");
		out.println("</h1>");
		out.println("<p>");
		out.println("Name of the student is : "+studentName);
		out.println("<br>");
		out.println("Selected Batch of the student is : "+batch);
		out.println("<br>");
		out.println("Selected Subject of student is : "+subject);	
		out.println("</p>");
		out.println("Elective Subjects ");
		out.println("<ul>");
		for(String elec : electives)	{
			out.println("<li>");
			out.println(elec);
			out.println("</li>");
		}
		out.println("</ul>");
		out.println("</body>");
		out.println("</html>");
	}

}
