package com.btljsp.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final Properties CFG = new Properties();
    private static String url, user, pass;
    private static String source = "N/A";

    static {
        try {
            // MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 1) Thử ClassLoader của thread hiện tại
            InputStream in = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("config.properties");
            if (in != null) {
                CFG.load(in);
                source = "classpath(config.properties) via TCCL";
            } else {
                // 2) Thử ClassLoader của chính lớp này
                in = DBConnection.class.getClassLoader()
                        .getResourceAsStream("config.properties");
                if (in != null) {
                    CFG.load(in);
                    source = "classpath(config.properties) via DBConnection.classloader";
                } else {
                    // 3) Thử đường dẫn tuyệt đối trong classpath
                    in = DBConnection.class.getResourceAsStream("/config.properties");
                    if (in != null) {
                        CFG.load(in);
                        source = "classpath(/config.properties) via DBConnection.getResourceAsStream";
                    }
                }
            }

            // Ưu tiên system properties nếu được set (-Ddb.url=...)
            if (System.getProperty("db.url") != null) CFG.setProperty("db.url", System.getProperty("db.url"));
            if (System.getProperty("db.user") != null) CFG.setProperty("db.user", System.getProperty("db.user"));
            if (System.getProperty("db.password") != null) CFG.setProperty("db.password", System.getProperty("db.password"));

            url  = CFG.getProperty("db.url");
            user = CFG.getProperty("db.user");
            pass = CFG.getProperty("db.password");

            if (url == null || user == null || pass == null) {
                StringBuilder miss = new StringBuilder();
                if (url == null)  miss.append("db.url ");
                if (user == null) miss.append("db.user ");
                if (pass == null) miss.append("db.password ");
                throw new IllegalStateException("Thiếu khóa cấu hình bắt buộc: " + miss + "(nguồn: " + source + ")");
            }

            System.out.println("[DBConnection] Loaded from " + source + " | url=" + url + " | user=" + user);
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Lỗi nạp cấu hình DB: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}
