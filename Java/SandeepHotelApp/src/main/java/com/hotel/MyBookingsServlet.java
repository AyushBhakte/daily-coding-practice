package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class MyBookingsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String ctx = request.getContextPath();

        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("uname") : null;

        if (username == null || username.isEmpty()) {
            response.sendRedirect("index.html");
            return;
        }

        String cancelIdStr = request.getParameter("cancelId");
        if (cancelIdStr != null && !cancelIdStr.isEmpty()) {
            try {
                int cancelId = Integer.parseInt(cancelIdStr);
                Connection conn = DBUtil.getConnection(getServletContext());
                PreparedStatement psCancel = conn.prepareStatement(
                    "UPDATE bookings SET status = 'CANCELLED' WHERE id = ? AND username = ?"
                );
                psCancel.setInt(1, cancelId);
                psCancel.setString(2, username);
                psCancel.executeUpdate();
                psCancel.close();
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <title>My Reservations - Sandeep Hotel</title>");
        out.println("  <link rel='stylesheet' href='" + ctx + "/css/style.css'>");
        out.println("  <link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'>");
        out.println("</head>");
        out.println("<body>");

        out.println("  <nav class='navbar'>");
        out.println("    <div class='brand'><i class='fa-solid fa-hotel' style='color: var(--accent-gold);'></i> <span>Sandeep</span> Hotel</div>");
        out.println("    <ul class='nav-links'>");
        out.println("      <li><a href='about'><i class='fa-solid fa-gauge'></i> Dashboard</a></li>");
        out.println("      <li><a href='rooms.html'><i class='fa-solid fa-bed'></i> Browse Rooms</a></li>");
        out.println("      <li><a href='my-bookings' class='active'><i class='fa-solid fa-list-check'></i> My Bookings</a></li>");
        out.println("      <li><a href='logout' style='color: var(--accent-rose);'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");
        out.println("    </ul>");
        out.println("    <div class='user-badge'>");
        out.println("      <div class='avatar'>" + Character.toUpperCase(username.charAt(0)) + "</div>");
        out.println("      <span>" + username + "</span>");
        out.println("    </div>");
        out.println("  </nav>");

        out.println("  <div class='container'>");
        out.println("    <div class='glass-card'>");
        out.println("      <h1 style='color: var(--accent-gold); margin-bottom: 1.5rem;'><i class='fa-solid fa-receipt'></i> Reservation History</h1>");
        out.println("      <table class='custom-table'>");
        out.println("        <thead>");
        out.println("          <tr><th>ID</th><th>Room</th><th>Check In</th><th>Check Out</th><th>Guests</th><th>Price</th><th>Status</th><th>Action</th></tr>");
        out.println("        </thead>");
        out.println("        <tbody>");

        try {
            Connection conn = DBUtil.getConnection(getServletContext());
            PreparedStatement ps = conn.prepareStatement(
                "SELECT b.id, b.check_in, b.check_out, b.guests, b.total_price, b.status, r.room_type " +
                "FROM bookings b JOIN rooms r ON b.room_id = r.id WHERE b.username = ? ORDER BY b.id DESC"
            );
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                int bId = rs.getInt("id");
                String rType = rs.getString("room_type");
                String checkIn = rs.getString("check_in");
                String checkOut = rs.getString("check_out");
                int guests = rs.getInt("guests");
                double totalPrice = rs.getDouble("total_price");
                String status = rs.getString("status");

                out.println("          <tr>");
                out.println("            <td>#RES-" + (1000 + bId) + "</td>");
                out.println("            <td><strong>" + rType + "</strong></td>");
                out.println("            <td>" + checkIn + "</td>");
                out.println("            <td>" + checkOut + "</td>");
                out.println("            <td>" + guests + "</td>");
                out.println("            <td><strong style='color:var(--accent-gold);'>$" + String.format("%.2f", totalPrice) + "</strong></td>");
                out.println("            <td>" + status + "</td>");
                
                if (status.equals("CONFIRMED")) {
                    out.println("            <td><a href='my-bookings?cancelId=" + bId + "' class='btn btn-outline' style='padding:0.3rem 0.6rem; font-size:0.8rem;' onclick='return confirm(\"Cancel reservation?\");'>Cancel</a></td>");
                } else {
                    out.println("            <td>Cancelled</td>");
                }
                out.println("          </tr>");
            }

            if (!hasBookings) {
                out.println("          <tr><td colspan='8' style='text-align:center; padding:2rem;'>No active reservations found.</td></tr>");
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            out.println("<tr><td colspan='8'>Error: " + e.getMessage() + "</td></tr>");
        }

        out.println("        </tbody>");
        out.println("      </table>");
        out.println("    </div>");
        out.println("  </div>");

        out.println("  <footer><p>&copy; 2026 Sandeep Hotel & Luxury Suites.</p></footer>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
