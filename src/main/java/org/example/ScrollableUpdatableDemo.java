package org.example;
/*
Lab 6: Scrollable and Updatable ResultSet
Objective
Write a Java program to retrieve and update student records using a scrollable and updatable ResultSet.
 */
import java.sql.*;

public class ScrollableUpdatableDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try {
            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            /*
            Navigate to specific rows using:
            rs.next() → move forward
            rs.previous() → move backward
            rs.first() / rs.last() → jump to first/last row
            rs.absolute(n) → jump to row number n
            Useful for pagination, editing specific rows, or browsing records interactively
             */
            // Step 3: Create scrollable and updatable statement
            Statement stmt = con.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE
            );

            // Step 4: Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            // Step 5: Move to second record
            if (rs.absolute(3)) {
                System.out.println("Before Update:");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));

                // Step 6: Update email
                rs.updateString("email", "updated.email@ntech.com");
                rs.updateRow();

                System.out.println("Email updated for second record.");
            } else {
                System.out.println("Less than 2 records in table.");
            }

            // Step 7: Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

