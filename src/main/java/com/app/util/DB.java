package com.app.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {
    private static final String URL =
            "jdbc:mysql://localhost:3306/securenotes?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "deepa";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new RuntimeException("MySQL driver not found", e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            throw new RuntimeException("DB connection failed", e);
        }
    }
}