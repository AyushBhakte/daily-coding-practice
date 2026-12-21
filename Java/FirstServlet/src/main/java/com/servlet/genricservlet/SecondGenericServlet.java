package com.servlet.genricservlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

/**
 * Servlet implementation class SecondGenericServlet
 */
public class SecondGenericServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>");
		out.println("Second Servlet");
		out.println("</title>");
		out.println("<head>");
		out.println("<body>");
		out.println("<h1>");
		out.println("Hello Brother!");
		out.println("</h1>");
		out.println("</body>");
		out.println("</html>");
		
		
	}

}
