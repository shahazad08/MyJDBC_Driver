package org.example;
/*
Lab 5: Delete Records Using JDBC
 Objective
Write a Java program to delete a student record from the students table based on a given ID using PreparedStatement.
 */

import java.sql.*;
import java.util.Scanner;

public class DeleteStudentById {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Student ID to delete: ");
            int studentId = sc.nextInt();

            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Step 3: Prepare SQL delete
            String query = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            // Step 4: Execute delete
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student record deleted successfully.");
            } else {
                System.out.println("No student found with ID " + studentId);
            }

            // Step 5: Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

