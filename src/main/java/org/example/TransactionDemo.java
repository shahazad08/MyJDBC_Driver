package org.example;
/*
Lab 9: Simple Transaction Management in JDBC
 Objective
Write a Java program to insert two student records into the database using JDBC transactions. If any operation fails, rollback all changes.
 */
import java.sql.*;

public class TransactionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try {
            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Step 3: Disable auto-commit
            con.setAutoCommit(false);

            // Step 4: Prepare insert statements
            String query = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            // First insert
            ps.setInt(1, 301);
            ps.setString(2, "Tanvi");
            ps.setString(3, "tanvi@ntech.com");
            ps.executeUpdate();

            // Second insert (simulate error by using duplicate ID or invalid data)
            ps.setInt(1, 302); // Duplicate ID to trigger exception
            ps.setString(2, "Karan");
            ps.setString(3, "karan@ntech.com");
            ps.executeUpdate();

            // Step 5: Commit if all successful
            con.commit();
            System.out.println("Transaction committed successfully.");

            // Step 6: Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Transaction failed. Rolling back...");
            e.printStackTrace();
            try {
                // Rollback on error
                Connection con = DriverManager.getConnection(url, user, password);
                con.rollback();
                con.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
    }
}
