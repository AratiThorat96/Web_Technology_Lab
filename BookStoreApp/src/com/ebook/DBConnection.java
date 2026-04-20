package com.ebook;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL =
            System.getenv().getOrDefault(
                    "BOOKSHOP_DB_URL",
                    "jdbc:mysql://localhost:3306/bookshop?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata");
    private static final String USERNAME =
            System.getenv().getOrDefault("BOOKSHOP_DB_USER", "bookshop_user");
    private static final String PASSWORD =
            System.getenv().getOrDefault("BOOKSHOP_DB_PASSWORD", "bookshop123");

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            throw new SQLException(
                    "MySQL JDBC Driver not found. Add mysql-connector-j.jar to Tomcat/lib or project classpath.",
                    exception);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
