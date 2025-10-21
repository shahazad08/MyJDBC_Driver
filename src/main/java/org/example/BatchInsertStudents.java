package org.example;
import java.sql.*;
/*
Lab 7: Batch Updates Using JDBC
Objective
Write a Java program to insert multiple student records into the students table using JDBC batch processing.
 */
public class BatchInsertStudents {
        public static void main(String[] args) {
            String url = "jdbc:mysql://localhost:3306/training_db";
            String user = "root";
            String password = "admin123";

            try {
                // Step 1: Load JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Step 2: Establish connection
                Connection con = DriverManager.getConnection(url, user, password);

                // Step 3: Disable auto-commit for batch
                con.setAutoCommit(false);

                // Step 4: Prepare SQL statement
                String query = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);

                // Step 5: Add multiple sets of values
                ps.setInt(1, 201);
                ps.setString(2, "Meena");
                ps.setString(3, "meena@ntech.com");
                ps.addBatch();

                ps.setInt(1, 202);
                ps.setString(2, "Rahul");
                ps.setString(3, "rahul@ntech.com");
                ps.addBatch();

                ps.setInt(1, 203);
                ps.setString(2, "Zoya");
                ps.setString(3, "zoya@ntech.com");
                ps.addBatch();

                // Step 6: Execute batch
                int[] results = ps.executeBatch();

                // Step 7: Commit transaction
                con.commit();
                System.out.println("Batch insert completed. Rows affected: " + results.length);

                // Step 8: Close resources
                ps.close();
                con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
