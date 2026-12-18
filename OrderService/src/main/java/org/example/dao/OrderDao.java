package org.example.dao;

import org.example.entity.Order;
import java.sql.SQLException;
import java.util.List;

public interface OrderDao {

    void create(Order order) throws SQLException;

    Order findById(int orderId) throws SQLException;

    void updateStatus(int orderId, String status) throws SQLException;

    void delete(int orderId) throws SQLException;

    List<Order> list() throws SQLException;
}
