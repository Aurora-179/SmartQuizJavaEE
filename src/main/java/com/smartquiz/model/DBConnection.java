package com.smartquiz.model;
import java.sql.Connection; import java.sql.DriverManager; import java.sql.SQLException;
public class DBConnection {
public static Connection connection() throws ClassNotFoundException, SQLException {
    String url = "jdbc:mysql://localhost:3306/smartquizdb?useSSL=false&serverTimezone=UTC";
    String username = "root";
    String password = "811983"; // မိမိ MySQL Password ထည့်ပါ

    Class.forName("com.mysql.cj.jdbc.Driver");
    return DriverManager.getConnection(url, username, password);
}
}