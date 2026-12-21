package com.hotel;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class AboutServlet (User Dashboard)
 */
public class AboutServlet extends HttpServlet {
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
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Get user from Session or Parameter
        HttpSession session = request.getSession(false);
        String user = (session != null) ? (String) session.getAttribute("uname") : null;
        
        if (user == null || user.isEmpty()) {
            user = request.getParameter("uname");
        }
        
        if (user == null || user.isEmpty()) {
            user = "Valued Guest";
        } else if (session != null) {
            session.setAttribute("uname", user);
        }

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("  <title>Sandeep Hotel - Guest Dashboard</title>");
        out.println("  <link rel='stylesheet' href='css/style.css'>");
        out.println("  <link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'>");
        out.println("</head>");
        out.println("<body>");

        // Navbar
        out.println("  <nav class='navbar'>");
        out.println("    <div class='brand'><i class='fa-solid fa-hotel' style='color: var(--accent-gold);'></i> <span>Sandeep</span> Hotel</div>");
        out.println("    <ul class='nav-links'>");
        out.println("      <li><a href='about' class='active'><i class='fa-solid fa-gauge'></i> Dashboard</a></li>");
        out.println("      <li><a href='rooms.html'><i class='fa-solid fa-bed'></i> Browse Rooms</a></li>");
        out.println("      <li><a href='my-bookings'><i class='fa-solid fa-list-check'></i> My Bookings</a></li>");
        out.println("      <li><a href='logout' style='color: var(--accent-rose);'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");
        out.println("    </ul>");
        out.println("    <div class='user-badge'>");
        out.println("      <div class='avatar'>" + Character.toUpperCase(user.charAt(0)) + "</div>");
        out.println("      <span>" + user + "</span>");
        out.println("    </div>");
        out.println("  </nav>");

        // Dashboard Header
        out.println("  <div class='hero-section' style='min-height: 40vh; background-image: url(\"images/hotel_hero.jpg\");'>");
        out.println("    <div class='hero-overlay'></div>");
        out.println("    <div class='hero-content'>");
        out.println("      <div class='hero-tag'>5-STAR LUXURY RESORT</div>");
        out.println("      <h1 class='hero-title'>Welcome to <span>Sandeep Hotel</span></h1>");
        out.println("      <p class='hero-subtitle'>Logged in User: <strong style='color: var(--accent-gold);'>" + user + "</strong>. Experience unparalleled luxury and comfort.</p>");
        out.println("    </div>");
        out.println("  </div>");

        // Main Container
        out.println("  <div class='container'>");

        // Quick Stats / Banner
        out.println("    <div style='display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 1.5rem; margin-bottom: 3rem;'>");
        out.println("      <div class='glass-card' style='padding: 1.5rem; text-align: center;'>");
        out.println("        <i class='fa-solid fa-bed' style='font-size: 2rem; color: var(--accent-gold); margin-bottom: 0.5rem;'></i>");
        out.println("        <h4 style='color: var(--text-secondary);'>Available Rooms</h4>");
        out.println("        <h2 style='color: #fff;'>12 Suites</h2>");
        out.println("      </div>");
        out.println("      <div class='glass-card' style='padding: 1.5rem; text-align: center;'>");
        out.println("        <i class='fa-solid fa-wifi' style='font-size: 2rem; color: var(--accent-emerald); margin-bottom: 0.5rem;'></i>");
        out.println("        <h4 style='color: var(--text-secondary);'>Complimentary</h4>");
        out.println("        <h2 style='color: #fff;'>Ultra WiFi</h2>");
        out.println("      </div>");
        out.println("      <div class='glass-card' style='padding: 1.5rem; text-align: center;'>");
        out.println("        <i class='fa-solid fa-bell-concierge' style='font-size: 2rem; color: var(--accent-gold); margin-bottom: 0.5rem;'></i>");
        out.println("        <h4 style='color: var(--text-secondary);'>Service</h4>");
        out.println("        <h2 style='color: #fff;'>24/7 Butler</h2>");
        out.println("      </div>");
        out.println("    </div>");

        // Instant Booking Form Section
        out.println("    <div class='glass-card' style='margin-bottom: 3rem;'>");
        out.println("      <h2 style='color: var(--accent-gold); margin-bottom: 1.5rem;'><i class='fa-solid fa-calendar-plus'></i> Instant Room Reservation</h2>");
        out.println("      <form action='book' method='post'>");
        out.println("        <div style='display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 1.25rem;'>");
        
        out.println("          <div class='form-group'>");
        out.println("            <label for='roomType'>Select Suite</label>");
        out.println("            <select id='roomType' name='roomId' class='form-control' required>");
        out.println("              <option value='1'>Standard Room ($120/night)</option>");
        out.println("              <option value='2' selected>Deluxe City View Suite ($220/night)</option>");
        out.println("              <option value='3'>Executive Suite ($380/night)</option>");
        out.println("              <option value='4'>Grand Penthouse Suite ($750/night)</option>");
        out.println("            </select>");
        out.println("          </div>");

        out.println("          <div class='form-group'>");
        out.println("            <label for='checkIn'>Check-In Date</label>");
        out.println("            <input type='date' id='checkIn' name='checkIn' class='form-control' required>");
        out.println("          </div>");

        out.println("          <div class='form-group'>");
        out.println("            <label for='checkOut'>Check-Out Date</label>");
        out.println("            <input type='date' id='checkOut' name='checkOut' class='form-control' required>");
        out.println("          </div>");

        out.println("          <div class='form-group'>");
        out.println("            <label for='guests'>Guests</label>");
        out.println("            <select id='guests' name='guests' class='form-control'>");
        out.println("              <option value='1'>1 Guest</option>");
        out.println("              <option value='2' selected>2 Guests</option>");
        out.println("              <option value='3'>3 Guests</option>");
        out.println("              <option value='4'>4 Guests</option>");
        out.println("            </select>");
        out.println("          </div>");

        out.println("        </div>");

        out.println("        <div style='margin-top: 1.5rem; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 1rem;'>");
        out.println("          <div>Total Estimate: <strong id='totalPrice' style='color: var(--accent-gold); font-size: 1.3rem;'>Select dates</strong></div>");
        out.println("          <button type='submit' class='btn btn-primary'><i class='fa-solid fa-check-circle'></i> Confirm Reservation</button>");
        out.println("        </div>");
        out.println("      </form>");
        out.println("    </div>");

        out.println("  </div>"); // Container end

        // Footer
        out.println("  <footer>");
        out.println("    <p>&copy; 2026 Sandeep Hotel & Luxury Suites. All rights reserved.</p>");
        out.println("  </footer>");

        out.println("  <script src='js/main.js'></script>");
        out.println("</body>");
        out.println("</html>");
    }

    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
