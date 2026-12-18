package org.example;

import org.example.service.OrderService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentOrderDemo {

    public static void main(String[] args) {

        System.out.println("Fixed Thread Pool Execution:");

        long startTime = System.currentTimeMillis();

        try (ExecutorService executor =
                     Executors.newFixedThreadPool(5)) {

            for (int i = 1; i <= 20; i++) {

                final int orderNumber = i;

                executor.submit(() -> {
                    try {
                        OrderService service = new OrderService();

                        service.placeOrder(
                                "Customer" + orderNumber,
                                3,
                                1
                        );

                    } catch (Exception e) {
                        System.out.println(
                                "Order failed: " + e.getMessage()
                        );
                    }
                });
            }
        }

        long fixedPoolTime =
                System.currentTimeMillis() - startTime;

        System.out.println(
                "Fixed Thread Pool Time: " + fixedPoolTime + " ms"
        );

        System.out.println("\nVirtual Thread Execution:");

        startTime = System.currentTimeMillis();

        try (ExecutorService executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 20; i++) {

                final int orderNumber = i;

                executor.submit(() -> {
                    try {
                        OrderService service = new OrderService();

                        service.placeOrder(
                                "VirtualCustomer" + orderNumber,
                                3,
                                1
                        );

                    } catch (Exception e) {
                        System.out.println(
                                "Order failed: " + e.getMessage()
                        );
                    }
                });
            }
        }

        long virtualThreadTime =
                System.currentTimeMillis() - startTime;

        System.out.println(
                "Virtual Thread Time: " + virtualThreadTime + " ms"
        );
    }
}
