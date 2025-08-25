package dao;

import db.OurStoreConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClientDAO {

    public boolean insertClient(String name, String phone, String email) {
        String sql = "INSERT INTO clients (name, phone, email) VALUES (?, ?, ?)";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, phone);
            stmt.setString(3, email);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean clientExists(String email) {
        String sql = "SELECT COUNT(*) FROM clients WHERE email = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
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

    public void selectAllClients() {
        String sql = "SELECT CustomerNumber, Name, Phone, Email FROM clients";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int customerNumber = rs.getInt("CustomerNumber");
                String name = rs.getString("Name");
                String phone = rs.getString("Phone");
                String email = rs.getString("Email");

                System.out.println(customerNumber + " | " + name + " | " + phone + " | " + email);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean updateClientInfo(int customerNumber, String newPhone, String newEmail) {
        String sql = "UPDATE clients SET phone = ?, email = ? WHERE customerNumber = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newPhone);
            stmt.setString(2, newEmail);
            stmt.setInt(3, customerNumber);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



}


