package org.example;

public class ProducerConsumerMain {

    public static void main(String[] args)
            throws InterruptedException {

        int ordersCount = 20;
        int consumersCount = 4;
        int ordersPerConsumer = 5;

        ShoeWarehouse warehouse = new ShoeWarehouse(5);

        Thread producer = new Thread(() -> {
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

        Thread[] consumers = new Thread[consumersCount];

        for (int i = 0; i < consumersCount; i++) {

            consumers[i] = new Thread(() -> {
                try {
                    for (int j = 0; j < ordersPerConsumer; j++) {
                        warehouse.fulfillOrder();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            consumers[i].start();
        }

        producer.start();

        producer.join();

        for (Thread consumer : consumers) {
            consumer.join();
        }

        System.out.println("Все заказы обработаны!");
    }
}