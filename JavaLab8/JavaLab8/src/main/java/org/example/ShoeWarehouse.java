package org.example;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {

    public static final List<String> SHOE_TYPES =
            List.of("Nike", "Adidas", "Puma", "Reebok");

    private final Queue<Order> orders = new ArrayDeque<>();
    private final int capacity;
    private ExecutorService consumerExecutor;

    public ShoeWarehouse(int capacity) {
        this.capacity = capacity;
    }

    public ShoeWarehouse(int capacity, int consumersCount) {
        this.capacity = capacity;
        this.consumerExecutor =
                Executors.newFixedThreadPool(consumersCount);
    }

    public synchronized void receiveOrder(Order order)
            throws InterruptedException {

        while (orders.size() == capacity) {
            wait();
        }

        orders.add(order);

        System.out.println("Заказ принят на склад: " + order);

        notifyAll();
    }

    public synchronized void fulfillOrder()
            throws InterruptedException {

        while (orders.isEmpty()) {
            wait();
        }

        Order order = orders.poll();

        System.out.println("Заказ обработан: " + order);

        notifyAll();
    }

    public void startConsumers(int consumersCount, int ordersPerConsumer) {

        for (int i = 0; i < consumersCount; i++) {

            consumerExecutor.submit(() -> {
                try {
                    for (int j = 0; j < ordersPerConsumer; j++) {
                        fulfillOrder();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }

    public void shutdownConsumers() throws InterruptedException {
        consumerExecutor.shutdown();

        if (!consumerExecutor.awaitTermination(1, TimeUnit.MINUTES)) {
            consumerExecutor.shutdownNow();

            throw new IllegalStateException(
                    "Потребители не завершили работу вовремя."
            );
        }
    }
}