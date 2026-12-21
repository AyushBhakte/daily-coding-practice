package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
public class LoginServlet extends HttpServlet {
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
            if (dbDriver != null && !dbDriver.isEmpty()) {
                Class.forName(dbDriver);
                this.conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String uname = request.getParameter("uname");
        String pass = request.getParameter("pass");
        
        try {
            // Lazy initialization fallback if connection was null
            if (conn == null || conn.isClosed()) {
                conn = DBUtil.getConnection(getServletContext());
            }

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM registration WHERE username=? AND pass=?");

            ps.setString(1, uname);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rs.close();
                ps.close();
                
                // Store user session
                HttpSession session = request.getSession(true);
                session.setAttribute("uname", uname);
                
                RequestDispatcher rd = request.getRequestDispatcher("about");
                rd.forward(request, response);
            } else {
                rs.close();
                ps.close();
                
                // Styled error alert banner
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
                out.println("<div class='container' style='max-width: 500px; margin-top: 2rem;'>");
                out.println("  <div class='alert alert-error'>");
                out.println("    <i class='fa-solid fa-triangle-exclamation' style='font-size: 1.5rem;'></i>");
                out.println("    <div><strong>Invalid Credentials!</strong><br>Please check your username and password.</div>");
                out.println("  </div>");
                out.println("</div></body></html>");

                RequestDispatcher rd = request.getRequestDispatcher("index.html");
                rd.include(request, response);
            }
        } catch (Exception e) {
            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<div class='container' style='max-width: 500px; margin-top: 2rem;'>");
            out.println("  <div class='alert alert-error'>");
            out.println("    <i class='fa-solid fa-triangle-exclamation' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Database Connection Error!</strong><br>" + e.getMessage() + "</div>");
            out.println("  </div>");
            out.println("</div></body></html>");
            
            RequestDispatcher rd = request.getRequestDispatcher("index.html");
            rd.include(request, response);
        }
    }

    /**
     * @see Servlet#destroy()
     */
    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
