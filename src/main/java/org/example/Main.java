package org.example;

import dao.ClientDAO;
import dao.Employees;
import dao.OrderDAO;

public class Main {
    public static void main(String[] args) {

        ClientDAO clientDAO = new ClientDAO();
        Employees employeeDAO = new Employees();
        OrderDAO dao = new OrderDAO();

        // --- Insert Client safely ---
        String clientName = "Tamuna";
        String clientPhone = "555555555";
        String clientEmail = "tamuna@gmail.com";

        if (!clientDAO.clientExists(clientEmail)) {
            boolean success = clientDAO.insertClient(clientName, clientPhone, clientEmail);
            if (success) System.out.println("Client added successfully!");
            else System.out.println("Failed to add client.");
        } else {
            System.out.println("Client already exists!");
        }

        boolean updated = clientDAO.updateClientInfo(1, "599999999", "tamuna_new@gmail.com");
        if (updated) System.out.println("Client info updated successfully!");
        else System.out.println("Failed to update client info.");

        // --- Insert Employee safely ---
        String empFirstName = "Luka";
        String empLastName = "Khabazishvili";
        String empJobTitle = "QA Tester";

        if (!employeeDAO.employeeExists(empFirstName, empLastName)) {
            boolean success = employeeDAO.insertEmployees(empFirstName, empLastName, empJobTitle);
            if (success) System.out.println("Employee added successfully!");
            else System.out.println("Failed to add Employee.");
        } else {
            System.out.println("Employee already exists!");
        }
        String employeeInfo = employeeDAO.selectEmployeeById(564);
        System.out.println("Employee info: " + employeeInfo);

        // --- Insert Order ---
        boolean success = dao.insertOrder(102, 193, "2025-08-25");
        if(success) {
            System.out.println("Order inserted successfully!");
        } else {
            System.out.println("Failed to insert order.");
        }
         // 193 არის კლიენტის CustomerID
        String orderInfo = OrderDAO.selectOrdersByClient(193);
        System.out.println(" order Info: " +  orderInfo);


        boolean detailsSuccess = dao.insertorder_details(1, 102, 5, 10);

        if(detailsSuccess) {
            System.out.println("Order details inserted successfully!");
        } else {
            System.out.println("Failed to insert order details.");
        }
        boolean updatesuccess = dao.updateOrderStatus(10248, "Shipped");

        if (updatesuccess) {
            System.out.println("Order status updated successfully!");
        } else {
            System.out.println("Failed to update order status.");
        }

        boolean Deletesuccess = dao.deleteOrder(10248); // აქ მიუთითე ის OrderID, რომელსაც წაშლავ

        if (Deletesuccess) {
            System.out.println("Order deleted successfully!");
        } else {
            System.out.println("Failed to delete order.");
        }

        boolean AllTestsuccess = dao.deleteAllTestOrders();

        if (AllTestsuccess) {
            System.out.println("All test orders and their details deleted successfully!");
        } else {
            System.out.println("Failed to delete test orders.");
        }



        clientDAO.selectAllClients();
        System.out.println("Order details for OrderID 102:");
        dao.selectOrderDetails(102);




    }
}
