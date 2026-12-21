package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SearchServlet
 */
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String query = request.getParameter("search");
		String engine = request.getParameter("engine");
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		if(engine.equals("google"))
		{
			response.sendRedirect("https://www.google.com/search?q="+query);
		}
		else if(engine.equals("bing")){
			response.sendRedirect("https://www.bing.com/search?q="+query);
			
		}
		else {
			out.println("<html><body>");
			out.println("<h2 style='color:red'>Invalid Input</h2>");
			out.println("</body><html>");
		}
	}

}
