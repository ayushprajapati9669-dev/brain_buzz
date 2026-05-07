package db;

import java.sql.*;

public class JDBCConnection {
	static Connection con;

    public static Connection getConnection() {
        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            String url = "jdbc:mysql://localhost:3306/brain_buzz";
            String user = "root";
            String pass = "Ayush7162@"; // apna password daalo

            con = DriverManager.getConnection(url, user, pass);

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

}
