package com.careerpilot.util;

import java.sql.Connection;

public class DBTest {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("SUCCESS: Connected to CareerPilot database!");
        } else {
            System.out.println("FAILED: Could not connect to database.");
        }
    }
}