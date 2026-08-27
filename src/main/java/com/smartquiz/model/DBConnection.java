package com.smartquiz.model;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static Properties props = new Properties();

    static {
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input != null) {
                props.load(input);
            }
        } catch (Exception e) {
            // db.properties is optional
        }
    }

    public static Connection connection() throws ClassNotFoundException, SQLException {
        String defaultUrl = "jdbc:mysql://localhost:3306/smartquizdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";
        String envUrl = System.getenv("DB_URL");
        String propUrl = props.getProperty("db.url");
        String url = (envUrl != null && !envUrl.trim().isEmpty()) ? envUrl : ((propUrl != null && !propUrl.trim().isEmpty()) ? propUrl : defaultUrl);

        String envUser = System.getenv("DB_USER");
        String propUser = props.getProperty("db.user");
        String username = (envUser != null && !envUser.trim().isEmpty()) ? envUser : ((propUser != null && !propUser.trim().isEmpty()) ? propUser : "root");

        String envPass = System.getenv("DB_PASSWORD");
        String propPass = props.getProperty("db.password");
        String password = (envPass != null) ? envPass : ((propPass != null) ? propPass : "811983");

        Class.forName("com.mysql.cj.jdbc.Driver");

        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            // Fallback attempt with empty password if default password fails
            if ("811983".equals(password)) {
                try {
                    return DriverManager.getConnection(url, username, "");
                } catch (SQLException ex) {
                    throw e; // throw original exception if fallback also fails
                }
            }
            throw e;
        }
    }
}