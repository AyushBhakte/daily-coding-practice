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

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Connection conn;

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
            // Handled dynamically via DBUtil
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String ctx = request.getContextPath();
        
        String uname = request.getParameter("uname");
        String pass = request.getParameter("pass");
        
        try {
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
                
                HttpSession session = request.getSession(true);
                session.setAttribute("uname", uname);
                
                response.sendRedirect("about");
            } else {
                rs.close();
                ps.close();
                
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='" + ctx + "/css/style.css'><link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'></head><body>");
                out.println("<div class='container' style='max-width: 500px; margin-top: 2rem;'>");
                out.println("  <div class='alert alert-error'>");
                out.println("    <i class='fa-solid fa-triangle-exclamation' style='font-size: 1.5rem;'></i>");
                out.println("    <div><strong>Invalid Credentials!</strong><br>Username or password incorrect. Please try again.</div>");
                out.println("  </div>");
                out.println("</div></body></html>");

                RequestDispatcher rd = request.getRequestDispatcher("index.html");
                rd.include(request, response);
            }
        } catch (Exception e) {
            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='" + ctx + "/css/style.css'><link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'></head><body>");
            out.println("<div class='container' style='max-width: 600px; margin-top: 2rem;'>");
            out.println("  <div class='alert alert-error'>");
            out.println("    <i class='fa-solid fa-triangle-exclamation' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Database Connection Error!</strong><br>" + e.getMessage() + "<br><br><small style='color:var(--text-secondary);'>Tip: Run schema.sql in MySQL and verify dbPass in web.xml.</small></div>");
            out.println("  </div>");
            out.println("</div></body></html>");
            
            RequestDispatcher rd = request.getRequestDispatcher("index.html");
            rd.include(request, response);
        }
    }

    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
