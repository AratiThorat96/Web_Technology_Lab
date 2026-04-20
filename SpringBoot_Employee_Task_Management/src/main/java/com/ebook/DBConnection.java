package com.ebook;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {
    private static final String PROPERTIES_FILE = "db.properties";
    private static final Properties PROPS = loadProperties();

    private static final String URL = PROPS.getProperty("db.url");
    private static final String USERNAME = PROPS.getProperty("db.user");
    private static final String PASSWORD = PROPS.getProperty("db.password");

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

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (in == null) {
                throw new IllegalStateException("Properties file not found: " + PROPERTIES_FILE);
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load properties file: " + PROPERTIES_FILE, e);
        }
        return props;
    }
}
