/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package que_4;

/**
 *
 * @author root
 */
//public class conn {
//    
//}

package que_4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conn {

    private static final String URL =
            "jdbc:mariadb://localhost:3306/companydb";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; // change this

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load MariaDB Driver (optional for newer JDBC, but safe)
            Class.forName("org.mariadb.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return con;
    }
}

