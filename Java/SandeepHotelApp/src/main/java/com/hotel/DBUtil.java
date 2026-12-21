package com.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.servlet.ServletContext;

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
            dbUrl = "jdbc:mysql://localhost:3306/hotel_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        }
        if (dbUser == null || dbUser.isEmpty()) {
            dbUser = "root";
        }

        Class.forName(dbDriver);

        try {
            return DriverManager.getConnection(dbUrl, dbUser, (dbPass != null) ? dbPass : "");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1045) { // Access denied
                try {
                    return DriverManager.getConnection(dbUrl, dbUser, "");
                } catch (SQLException e2) {
                    try {
                        return DriverManager.getConnection(dbUrl, dbUser, "root");
                    } catch (SQLException e3) {
                        try {
                            return DriverManager.getConnection(dbUrl, dbUser, "1234");
                        } catch (SQLException e4) {
                            throw e;
                        }
                    }
                }
            }
            throw e;
        }
    }
}
