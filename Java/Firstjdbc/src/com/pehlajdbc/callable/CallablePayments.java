package com.pehlajdbc.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Types;

public class CallablePayments {

    public static void main(String[] args) throws Exception {

        String user = "root";
        String pass = "root";
        String url = "jdbc:mysql://localhost:3306/paymentdb";

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection connection =
                DriverManager.getConnection(url, user, pass);

/*        CallableStatement csmt =
                connection.prepareCall("{call getAllPayments()}");                
        ResultSet rs = csmt.executeQuery();

        while (rs.next()) {
            System.out.print(rs.getInt(1) + " ");
            System.out.print(rs.getInt(2) + " ");
            System.out.print(rs.getString(3) + " ");
            System.out.print(rs.getString(4) + " ");
            System.out.println();
        }
*/
        
        CallableStatement csmt =
                connection.prepareCall("{call getRecieverById(?,?)}");
        
        csmt.setInt(1, 101);
        csmt.registerOutParameter(2, Types.VARCHAR);
        csmt.execute();
        
        String rname = csmt.getString(2);
        System.out.println(rname);
        
         
     //   rs.close();
        csmt.close();
        connection.close();
    }
}