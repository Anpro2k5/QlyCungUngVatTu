package com.btljsp;

import com.btljsp.utils.DBConnection;
import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection c = DBConnection.getConnection()) {
            System.out.println("OK connected: " + (c != null));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


