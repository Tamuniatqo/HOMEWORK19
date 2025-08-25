package dao;

import db.OurStoreConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderDAO {


    public boolean insertOrder(int orderID, int customerID, String orderDate) {
        String sql = "INSERT INTO orders (OrderID, CustomerID, OrderDate) VALUES (?, ?, ?)";

        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, orderID);       // OrderID
            stmt.setInt(2, customerID);    // CustomerID
            stmt.setString(3, orderDate);  // OrderDate

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }




    public boolean insertorder_details(int orderDetailID, int orderID, int productID, int quantity) {
        String sql = "INSERT INTO order_details (OrderDetailID, OrderID, ProductID, Quantity) VALUES (?, ?, ?, ?)";

        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, orderDetailID); // OrderDetailID
            stmt.setInt(2, orderID);       // OrderID
            stmt.setInt(3, productID);     // ProductID
            stmt.setInt(4, quantity);      // Quantity

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public static String selectOrdersByClient(int customerID) {
        String sql = "SELECT OrderID, OrderDate, EmployeeID, ShipperID FROM orders WHERE CustomerID = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerID);
            ResultSet rs = stmt.executeQuery();

            boolean hasOrders = false;
            while (rs.next()) {
                hasOrders = true;
                int orderId = rs.getInt("OrderID");
                String orderDate = rs.getString("OrderDate");
                int employeeId = rs.getInt("EmployeeID");
                int shipperId = rs.getInt("ShipperID");

                System.out.println("OrderID: " + orderId +
                        ", OrderDate: " + orderDate +
                        ", EmployeeID: " + employeeId +
                        ", ShipperID: " + shipperId);
            }

            if (!hasOrders) {
                System.out.println("This client has no orders.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sql;
    }

    public void selectOrderDetails(int orderID) {
        String sql = "SELECT OrderDetailID, ProductID, Quantity FROM order_details WHERE OrderID = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, orderID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int orderDetailID = rs.getInt("OrderDetailID");
                int productID = rs.getInt("ProductID");
                int quantity = rs.getInt("Quantity");

                System.out.println(orderDetailID + " | ProductID: " + productID + " | Quantity: " + quantity);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean updateOrderStatus(int orderID, String status) {
        String sql = "UPDATE orders SET Status = ? WHERE OrderID = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, orderID);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean deleteOrder(int orderID) {
        String sql = "DELETE FROM orders WHERE OrderID = ?";
        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, orderID);

            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAllTestOrders() {

        String sqlDeleteDetails = "DELETE FROM order_details WHERE OrderID > 1000";
        String sqlDeleteOrders = "DELETE FROM orders WHERE OrderID > 1000";

        try (Connection conn = OurStoreConnectionManager.getConnection();
             PreparedStatement stmtDetails = conn.prepareStatement(sqlDeleteDetails);
             PreparedStatement stmtOrders = conn.prepareStatement(sqlDeleteOrders)) {

            int detailsDeleted = stmtDetails.executeUpdate();
            int ordersDeleted = stmtOrders.executeUpdate();

            System.out.println("Deleted " + detailsDeleted + " order details and " + ordersDeleted + " orders.");
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    }







