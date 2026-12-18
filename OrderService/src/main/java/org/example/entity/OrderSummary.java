package org.example.entity;

public record OrderSummary(
        int orderId,
        String customerName,
        String productName,
        int quantity,
        double totalAmount,
        String status
) {}
