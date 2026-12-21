package com.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.servlet.ServletContext;

/**
 * Helper class to centralize database connection logic.
 */
public class DBUtil {

    public static Connection getConnection(ServletContext context) throws SQLException, ClassNotFoundException {
        String dbDriver = context.getInitParameter("dbDriver");
        String dbUrl = context.getInitParameter("dbUrl");
        String dbUser = context.getInitParameter("dbUser");
        String dbPass = context.getInitParameter("dbPass");

        if (dbDriver == null || dbDriver.isEmpty()) {
            dbDriver = "com.mysql.cj.jdbc.Driver";
        }
        if (dbUrl == null || dbUrl.isEmpty()) {
            dbUrl = "jdbc:mysql://localhost:3306/hotel_db?useSSL=false&allowPublicKeyRetrieval=true";
        }
        if (dbUser == null) dbUser = "root";
        if (dbPass == null) dbPass = "root";

        Class.forName(dbDriver);
        return DriverManager.getConnection(dbUrl, dbUser, dbPass);
    }
}
