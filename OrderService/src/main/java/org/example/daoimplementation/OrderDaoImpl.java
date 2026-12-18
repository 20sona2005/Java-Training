package org.example.daoimplementation;

import org.example.connection.DBConnection;
import org.example.dao.OrderDao;
import org.example.entity.Order;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    @Override
    public void create(Order order) throws SQLException {

        String sql = "INSERT INTO orders " +
                "(customer_name, product_id, quantity, total_amount, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, order.customerName());
            ps.setInt(2, order.productId());
            ps.setInt(3, order.quantity());
            ps.setDouble(4, order.totalAmount());
            ps.setString(5, order.status());

            ps.executeUpdate();

            System.out.println("Order created successfully.");
        }
    }

    @Override
    public Order findById(int orderId) throws SQLException {

        String sql = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Order(
                            rs.getInt("order_id"),
                            rs.getString("customer_name"),
                            rs.getInt("product_id"),
                            rs.getInt("quantity"),
                            rs.getDouble("total_amount"),
                            rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public void updateStatus(int orderId, String status)
            throws SQLException {

        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            ps.executeUpdate();

            System.out.println("Order status updated.");
        }
    }

    @Override
    public void delete(int orderId) throws SQLException {

        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.executeUpdate();

            System.out.println("Order deleted.");
        }
    }

    @Override
    public List<Order> list() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                orders.add(new Order(
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_amount"),
                        rs.getString("status")
                ));
            }
        }

        return orders;
    }
}
