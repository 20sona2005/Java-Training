package org.example;

import org.example.connection.DBConnection;
import org.example.entity.OrderSummary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderSummaryDemo {

    public static void main(String[] args) {

        String sql = "SELECT * FROM vw_order_summary";

        List<OrderSummary> summaries = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OrderSummary summary = new OrderSummary(
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_amount"),
                        rs.getString("status")
                );

                summaries.add(summary);
            }

            System.out.println("Order Summary:");

            summaries.forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

