
package org.example;

import org.example.dao.OrderDao;
import org.example.daoimplementation.OrderDaoImpl;
import org.example.entity.Order;
import org.example.service.OrderService;

public class Main {

    public static void main(String[] args) {

        try {

            OrderDao dao = new OrderDaoImpl();

            // Create order
            Order order = new Order(
                    0, "Arun", 1, 1, 50000, "PLACED"
            );

            dao.create(order);

            // Display all orders
            System.out.println("\nAll Orders:");
            dao.list().forEach(System.out::println);

            // Find order by ID
            System.out.println("\nFind Order:");
            System.out.println(dao.findById(1));

            // Update order status
            dao.updateStatus(1, "SHIPPED");

            // Verify updated order
            System.out.println("\nUpdated Order:");
            System.out.println(dao.findById(1));

            // Delete demonstration
            // Uncomment this line to test deletion.
            // dao.delete(1);

            System.out.println();

            OrderService service = new OrderService();

            // Successful order
            service.placeOrder("Ravi", 2, 2);

            // Insufficient stock
            service.placeOrder("Priya", 2, 1000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

