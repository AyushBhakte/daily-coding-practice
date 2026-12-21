package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LogIn
 */

public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username = request.getParameter("username");
		String password= request.getParameter("password");
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();
		
		out.println("<html><body>");
		out.println("<title>");
		out.println("Log In");
		out.println("</title>");
		
		if("admin1".equals(username) && "admin123".equals(password)) {
			
			
			   out.println("<html>");
			    out.println("<head>");
			    out.println("<title>Login Successful</title>");
			    out.println("<style>");
			    out.println("body{");
			    out.println("margin:0;");
			    out.println("font-family:Arial,sans-serif;");
			    out.println("background:linear-gradient(135deg,#4facfe,#00f2fe);");
			    out.println("display:flex;");
			    out.println("justify-content:center;");
			    out.println("align-items:center;");
			    out.println("height:100vh;");
			    out.println("}");
			    out.println(".card{");
			    out.println("background:white;");
			    out.println("padding:40px;");
			    out.println("border-radius:15px;");
			    out.println("box-shadow:0 8px 20px rgba(0,0,0,0.3);");
			    out.println("text-align:center;");
			    out.println("width:400px;");
			    out.println("}");
			    out.println("h1{color:#28a745;}");
			    out.println("h2{color:#333;}");
			    out.println("p{color:#666;font-size:16px;}");
			    out.println("a{");
			    out.println("display:inline-block;");
			    out.println("margin-top:20px;");
			    out.println("padding:12px 25px;");
			    out.println("background:#007bff;");
			    out.println("color:white;");
			    out.println("text-decoration:none;");
			    out.println("border-radius:6px;");
			    out.println("}");
			    out.println("a:hover{background:#0056b3;}");
			    out.println("</style>");
			    out.println("</head>");
			    out.println("<body>");

			    out.println("<div class='card'>");
			    out.println("<h1>✔ Login Successful</h1>");
			    out.println("<h2>Welcome, Admin!</h2>");
			    out.println("<p>You have successfully logged in to the Admin Dashboard.</p>");
			    out.println("<a href='index.html'>Logout</a>");
			    out.println("</div>");

			    out.println("</body>");
			    out.println("</html>");
            
		}
		else {
			
			  out.println("<html>");
			    out.println("<head>");
			    out.println("<title>Login Failed</title>");
			    out.println("<style>");
			    out.println("body{font-family:Arial;background:#f8f9fa;display:flex;justify-content:center;align-items:center;height:100vh;}");
			    out.println(".card{background:white;padding:35px;border-radius:12px;box-shadow:0 5px 15px rgba(0,0,0,0.2);text-align:center;}");
			    out.println("h1{color:red;}");
			    out.println("a{display:inline-block;margin-top:20px;padding:10px 20px;background:#dc3545;color:white;text-decoration:none;border-radius:5px;}");
			    out.println("</style>");
			    out.println("</head>");
			    out.println("<body>");

			    out.println("<div class='card'>");
			    out.println("<h1>✖ Wrong Credentials</h1>");
			    out.println("<p>Please enter the correct username and password.</p>");
			    out.println("<a href='index.html'>Try Again</a>");
			    out.println("</div>");

			    out.println("</body>");
			    out.println("</html>");
			
		}
		
		out.println("</html></body>");
		
	}

}
