package org.example;
/*
Lab 1: JDBC Connection and Insert Operation
Objective
Establish a JDBC connection to a MySQL database and insert a record into a table using PreparedStatement.
 */
import java.sql.*;

public class InsertStudent {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/training_db";
        String user = "root";
        String password = "admin123";

        try {
            // Step 1: Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Is Connection is Valid"+con.isValid(0));

            // Step 3: Prepare SQL statement
            String query = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            // Step 4: Set parameters
            ps.setInt(1, 103);
            ps.setString(2, "Ravi");
            ps.setString(3, "ravi@ntech.com");

            // Step 5: Execute
            int rows = ps.executeUpdate();
            System.out.println(rows + " row(s) inserted.");

            // Step 6: Close connection
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
