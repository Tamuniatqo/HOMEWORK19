package dao;

import db.OurStoreConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Employees {

    public boolean insertEmployees(String firstName, String lastName, String jobTitle) {
        String sql = "INSERT INTO Employees (firstName, lastName, jobTitle) VALUES (?, ?, ?)";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, jobTitle);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }


    }
    public boolean employeeExists(String firstName, String lastName) {
        String sql = "SELECT COUNT(*) FROM employees WHERE firstName = ? AND lastName = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }

    public String selectEmployeeById(int employeeId) {
        String sql = "SELECT EmployeeID, FirstName, LastName, BirthDate, Notes FROM employees WHERE EmployeeID = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("EmployeeID: " + rs.getInt("EmployeeID"));
                System.out.println("FirstName: " + rs.getString("FirstName"));
                System.out.println("LastName: " + rs.getString("LastName"));
                System.out.println("BirthDate: " + rs.getDate("BirthDate"));
                System.out.println("Notes: " + rs.getString("Notes"));
            } else {
                System.out.println("Employee not found with ID: " + employeeId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sql;
    }
}

