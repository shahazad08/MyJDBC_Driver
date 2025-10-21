package org.example;
/*
Lab 4: Update Records Using JDBC
Objective
Write a Java program to update a student’s email address in the students table based on their ID using PreparedStatement.
 */
import java.sql.*;
import java.util.Scanner;

public class UpdateStudentEmail {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Student ID to update: ");
            int studentId = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter new email: ");
            String newEmail = sc.nextLine();

            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Step 3: Prepare SQL update
            String query = "UPDATE students SET email = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, newEmail);
            ps.setInt(2, studentId);

            // Step 4: Execute update
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Email updated successfully.");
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

