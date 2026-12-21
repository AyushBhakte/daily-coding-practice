package com.servlet.genricservlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ThiirdServlet
 */

public class ThiirdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>");
		out.println("Third Servlet");
		out.println("</title>");
		out.println("<head>");
		out.println("<body>");
		out.println("<h1>");
		out.println("Online lecture are Boring!");
		out.println("</h1>");
		out.println("<p>");
		out.println("We need offline lecture");
		out.println("</p1>");
		out.println("<body>");
		out.println("<html>");

	}

	}


