package org.example.entity;

public record Order(
        int orderId,
        String customerName,
        int productId,
        int quantity,
        double totalAmount,
        String status
) {
}
