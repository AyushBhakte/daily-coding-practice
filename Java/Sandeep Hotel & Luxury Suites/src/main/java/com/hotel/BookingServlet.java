package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class BookingServlet
 */
public class BookingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("uname") : null;

        if (username == null || username.isEmpty()) {
            response.sendRedirect("index.html");
            return;
        }

        String roomIdStr = request.getParameter("roomId");
        String checkInStr = request.getParameter("checkIn");
        String checkOutStr = request.getParameter("checkOut");
        String guestsStr = request.getParameter("guests");

        try {
            int roomId = Integer.parseInt(roomIdStr);
            int guests = Integer.parseInt(guestsStr);
            LocalDate checkIn = LocalDate.parse(checkInStr);
            LocalDate checkOut = LocalDate.parse(checkOutStr);

            long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
            if (nights <= 0) nights = 1;

            Connection conn = DBUtil.getConnection(getServletContext());

            // Fetch room price per night
            double pricePerNight = 150.0;
            PreparedStatement psRoom = conn.prepareStatement("SELECT price_per_night FROM rooms WHERE id = ?");
            psRoom.setInt(1, roomId);
            ResultSet rsRoom = psRoom.executeQuery();
            if (rsRoom.next()) {
                pricePerNight = rsRoom.getDouble("price_per_night");
            }
            rsRoom.close();
            psRoom.close();

            double totalPrice = nights * pricePerNight;

            // Insert into bookings table
            PreparedStatement psBook = conn.prepareStatement(
                "INSERT INTO bookings (username, room_id, check_in, check_out, guests, total_price, status) VALUES (?, ?, ?, ?, ?, ?, 'CONFIRMED')"
            );
            psBook.setString(1, username);
            psBook.setInt(2, roomId);
            psBook.setObject(3, checkIn);
            psBook.setObject(4, checkOut);
            psBook.setInt(5, guests);
            psBook.setDouble(6, totalPrice);

            int rows = psBook.executeUpdate();
            psBook.close();
            conn.close();

            if (rows > 0) {
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
                out.println("<div class='container' style='max-width: 600px; margin-top: 3rem;'>");
                out.println("  <div class='glass-card' style='text-align: center;'>");
                out.println("    <div style='font-size: 3rem; color: var(--accent-emerald); margin-bottom: 1rem;'><i class='fa-solid fa-circle-check'></i></div>");
                out.println("    <h2 style='color: var(--accent-gold); margin-bottom: 0.5rem;'>Reservation Confirmed!</h2>");
                out.println("    <p style='color: var(--text-secondary); margin-bottom: 1.5rem;'>Thank you, <strong>" + username + "</strong>. Your luxury stay has been booked successfully.</p>");
                out.println("    <div style='background: rgba(10,13,20,0.6); padding: 1rem; border-radius: var(--radius-md); text-align: left; margin-bottom: 1.5rem;'>");
                out.println("      <p><strong>Check-In:</strong> " + checkIn + "</p>");
                out.println("      <p><strong>Check-Out:</strong> " + checkOut + " (" + nights + " nights)</p>");
                out.println("      <p><strong>Total Amount Paid:</strong> $" + String.format("%.2f", totalPrice) + "</p>");
                out.println("    </div>");
                out.println("    <a href='my-bookings' class='btn btn-primary'><i class='fa-solid fa-receipt'></i> View My Bookings</a>");
                out.println("  </div>");
                out.println("</div></body></html>");
            } else {
                out.println("<p>Booking failed. Please try again.</p>");
            }

        } catch (Exception e) {
            out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<div class='container' style='max-width: 600px; margin-top: 3rem;'>");
            out.println("  <div class='alert alert-error'>");
            out.println("    <i class='fa-solid fa-circle-exclamation' style='font-size: 1.5rem;'></i>");
            out.println("    <div><strong>Booking Error</strong><br>" + e.getMessage() + "</div>");
            out.println("  </div>");
            out.println("  <a href='about' class='btn btn-outline'>Back to Dashboard</a>");
            out.println("</div></body></html>");
        }
    }
}
