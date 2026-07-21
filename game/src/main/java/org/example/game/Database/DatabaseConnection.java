package org.example.game.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static String URL = "jdbc:mysql://localhost/farmfrenzy";
    private static String Username = "root";
    private static String pass = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL,Username,pass);

        } catch (ClassNotFoundException ex) {
            throw new SQLException("Cant connect to MySQL !",ex);
        }
    }

}
