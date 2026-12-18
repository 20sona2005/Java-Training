
package org.example.service;

import org.example.connection.DBConnection;

import java.sql.*;

public class OrderService {

    public int placeOrder(
            String customerName,
            int productId,
            int quantity
    ) throws SQLException {

        String sql = "{CALL sp_place_order(?, ?, ?, ?, ?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            // IN parameters
            cs.setString(1, customerName);
            cs.setInt(2, productId);
            cs.setInt(3, quantity);

            // OUT parameters
            cs.registerOutParameter(4, Types.INTEGER);
            cs.registerOutParameter(5, Types.VARCHAR);

            cs.execute();

            int orderId = cs.getInt(4);
            String message = cs.getString(5);

            System.out.println(message);

            if (orderId == -1) {
                System.out.println("Transaction rolled back.");
            } else {
                System.out.println("Order ID: " + orderId);
            }

            return orderId;
        }
    }
}
