package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ContactServlet
 */
public class ContactServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        try {
            Connection conn = DBUtil.getConnection(getServletContext());
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO contact_messages (name, email, message) VALUES (?, ?, ?)"
            );
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, message);
            ps.executeUpdate();
            ps.close();
            conn.close();

            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<div class='container' style='max-width: 550px; margin-top: 3rem;'>");
            out.println("  <div class='alert alert-success'>");
            out.println("    <i class='fa-solid fa-circle-check' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Message Sent!</strong><br>Thank you " + name + ". Our concierge team will reach out to " + email + " shortly.</div>");
            out.println("  </div>");
            out.println("</div></body></html>");

            RequestDispatcher rd = request.getRequestDispatcher("contact.html");
            rd.include(request, response);
        } catch (Exception e) {
            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<div class='container' style='max-width: 550px; margin-top: 3rem;'>");
            out.println("  <div class='alert alert-error'>");
            out.println("    <i class='fa-solid fa-circle-exclamation' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Submission Error</strong><br>" + e.getMessage() + "</div>");
            out.println("  </div>");
            out.println("</div></body></html>");

            RequestDispatcher rd = request.getRequestDispatcher("contact.html");
            rd.include(request, response);
        }
    }
}
