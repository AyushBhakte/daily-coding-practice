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

/**
 * Servlet implementation class MyBookingsServlet
 */
public class MyBookingsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("uname") : null;

        if (username == null || username.isEmpty()) {
            response.sendRedirect("index.html");
            return;
        }

        // Handle Cancellation Request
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
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("  <title>My Reservations - Sandeep Hotel</title>");
        out.println("  <link rel='stylesheet' href='css/style.css'>");
        out.println("  <link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'>");
        out.println("</head>");
        out.println("<body>");

        // Navbar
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
        out.println("      <div style='display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem; flex-wrap: wrap; gap: 1rem;'>");
        out.println("        <div>");
        out.println("          <h1 style='color: var(--accent-gold); margin-bottom: 0.25rem;'><i class='fa-solid fa-receipt'></i> My Reservation History</h1>");
        out.println("          <p style='color: var(--text-secondary);'>Manage your past and upcoming stays at Sandeep Hotel</p>");
        out.println("        </div>");
        out.println("        <a href='about' class='btn btn-primary'><i class='fa-solid fa-plus'></i> Book New Suite</a>");
        out.println("      </div>");

        out.println("      <div class='table-responsive'>");
        out.println("        <table class='custom-table'>");
        out.println("          <thead>");
        out.println("            <tr>");
        out.println("              <th>Booking ID</th>");
        out.println("              <th>Room Suite</th>");
        out.println("              <th>Check In</th>");
        out.println("              <th>Check Out</th>");
        out.println("              <th>Guests</th>");
        out.println("              <th>Total Price</th>");
        out.println("              <th>Status</th>");
        out.println("              <th>Action</th>");
        out.println("            </tr>");
        out.println("          </thead>");
        out.println("          <tbody>");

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

                out.println("            <tr>");
                out.println("              <td>#RES-" + (1000 + bId) + "</td>");
                out.println("              <td><strong style='color:#fff;'>" + rType + "</strong></td>");
                out.println("              <td>" + checkIn + "</td>");
                out.println("              <td>" + checkOut + "</td>");
                out.println("              <td>" + guests + "</td>");
                out.println("              <td><strong style='color: var(--accent-gold);'>$" + String.format("%.2f", totalPrice) + "</strong></td>");
                
                String badgeClass = status.equals("CONFIRMED") ? "status-confirmed" : "status-cancelled";
                out.println("              <td><span class='status-badge " + badgeClass + "'>" + status + "</span></td>");
                
                if (status.equals("CONFIRMED")) {
                    out.println("              <td><a href='my-bookings?cancelId=" + bId + "' class='btn btn-danger' style='padding: 0.35rem 0.75rem; font-size: 0.8rem;' onclick='return confirm(\"Are you sure you want to cancel this reservation?\");'><i class='fa-solid fa-xmark'></i> Cancel</a></td>");
                } else {
                    out.println("              <td><span style='color: var(--text-muted); font-size: 0.85rem;'>Cancelled</span></td>");
                }
                out.println("            </tr>");
            }

            if (!hasBookings) {
                out.println("            <tr>");
                out.println("              <td colspan='8' style='text-align: center; padding: 3rem; color: var(--text-secondary);'>");
                out.println("                <i class='fa-solid fa-calendar-xmark' style='font-size: 2.5rem; margin-bottom: 1rem; color: var(--text-muted); display: block;'></i>");
                out.println("                You currently have no active or past reservations.");
                out.println("              </td>");
                out.println("            </tr>");
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            out.println("<tr><td colspan='8' style='color: var(--accent-rose);'>Error loading reservations: " + e.getMessage() + "</td></tr>");
        }

        out.println("          </tbody>");
        out.println("        </table>");
        out.println("      </div>");
        out.println("    </div>");
        out.println("  </div>");

        out.println("  <footer>");
        out.println("    <p>&copy; 2026 Sandeep Hotel & Luxury Suites. All rights reserved.</p>");
        out.println("  </footer>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
