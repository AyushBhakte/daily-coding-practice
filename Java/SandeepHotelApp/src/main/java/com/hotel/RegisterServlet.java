package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Connection conn;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = getServletContext();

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
            // Handled via DBUtil
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String ctx = request.getContextPath();
        
        String userName = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
    
        try {
            if (conn == null || conn.isClosed()) {
                conn = DBUtil.getConnection(getServletContext());
            }

            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO registration(username,pass,email) VALUES (?,?,?)");
            pstmt.setString(1, userName);
            pstmt.setString(2, password);
            pstmt.setString(3, email);
            
            int row = pstmt.executeUpdate();
            pstmt.close();

            if (row > 0) {
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='" + ctx + "/css/style.css'><link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'></head><body>");
                out.println("<div class='container' style='max-width: 500px; margin-top: 2rem;'>");
                out.println("  <div class='alert alert-success'>");
                out.println("    <i class='fa-solid fa-circle-check' style='font-size: 1.5rem;'></i>");
                out.println("    <div><strong>Registration Successful!</strong><br>Welcome aboard, " + userName + ". Please sign in below.</div>");
                out.println("  </div>");
                out.println("</div></body></html>");

                RequestDispatcher rd = request.getRequestDispatcher("index.html");
                rd.include(request, response);
            } else {
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='" + ctx + "/css/style.css'><link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'></head><body>");
                out.println("<div class='container' style='max-width: 500px; margin-top: 2rem;'>");
                out.println("  <div class='alert alert-error'>");
                out.println("    <i class='fa-solid fa-circle-exclamation' style='font-size: 1.5rem;'></i>");
                out.println("    <div><strong>Registration Failed</strong><br>Unable to save user data. Please try again.</div>");
                out.println("  </div>");
                out.println("</div></body></html>");
                
                RequestDispatcher rd = request.getRequestDispatcher("Registration.html");
                rd.include(request, response);
            }
        } catch (Exception e) {
            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='" + ctx + "/css/style.css'><link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'></head><body>");
            out.println("<div class='container' style='max-width: 600px; margin-top: 2rem;'>");
            out.println("  <div class='alert alert-error'>");
            out.println("    <i class='fa-solid fa-circle-exclamation' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Database Connection Error!</strong><br>" + e.getMessage() + "<br><br><small style='color:var(--text-secondary);'>Tip: Ensure MySQL is running and run schema.sql.</small></div>");
            out.println("  </div>");
            out.println("</div></body></html>");

            RequestDispatcher rd = request.getRequestDispatcher("Registration.html");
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
