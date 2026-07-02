package com.fashion_store.util;

import java.sql.Connection;

public class db {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();

            if (conn != null) {
                System.out.println("✅ Connection is WORKING!");
            } else {
                System.out.println("❌ Connection FAILED!");
            }

        } catch (Exception e) {
            System.out.println("❌ Error while connecting to database!");
            e.printStackTrace();
        }
    }
}