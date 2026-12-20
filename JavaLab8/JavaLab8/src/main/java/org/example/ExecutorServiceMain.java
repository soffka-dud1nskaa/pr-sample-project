package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceMain {

    public static void main(String[] args)
            throws InterruptedException {

        int ordersCount = 20;
        int consumersCount = 4;
        int ordersPerConsumer = 5;

        ShoeWarehouse warehouse =
                new ShoeWarehouse(5, consumersCount);

        ExecutorService producerExecutor =
                Executors.newFixedThreadPool(2);

        warehouse.startConsumers(consumersCount, ordersPerConsumer);

        producerExecutor.submit(() -> {
            try {
                for (int i = 1; i <= ordersCount; i++) {

                    String shoeType = ShoeWarehouse.SHOE_TYPES
                            .get((i - 1) % ShoeWarehouse.SHOE_TYPES.size());

                    Order order = new Order(i, shoeType, 2);

                    warehouse.receiveOrder(order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producerExecutor.shutdown();

        if (!producerExecutor.awaitTermination(1, TimeUnit.MINUTES)) {
            producerExecutor.shutdownNow();

            throw new IllegalStateException(
                    "Производитель не завершил работу вовремя."
            );
        }

        warehouse.shutdownConsumers();

        System.out.println(
                "Все заказы обработаны через ExecutorService!"
        );
    }
}