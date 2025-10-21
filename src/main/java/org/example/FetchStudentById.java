package org.example;
/*
Lab 3: Fetch Records Using PreparedStatement
Objective
Write a Java program to retrieve a student’s details from the students table based on a given ID using PreparedStatement.
 */
import java.sql.*;
import java.util.Scanner;

public class FetchStudentById {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Step 3: Prepare SQL query
            String query = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            // Step 4: Execute query
            ResultSet rs = ps.executeQuery();

            // Step 5: Process result
            if (rs.next()) {
                System.out.println("Student Found:");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
            } else {
                System.out.println("No student found with ID " + studentId);
            }

            // Step 6: Close resources
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

