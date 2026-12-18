package pl.bsjhx.katas.threads.module5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task_3_Module_5_CompletableFuture4_Executors {

    public static void main(String[] args) {
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        try (var service = new Service()) {
            for (int i = 0; i < 10; i++) {
                int orderId = i + 1;
                futures.add(service.processOrder(orderId));
            }

            futures.forEach(CompletableFuture::join);
        }
    }

    private static class Service implements AutoCloseable {

        private final ExecutorService ioExecutor = Executors.newFixedThreadPool(5);
        private final ExecutorService cpuExecutor = Executors.newFixedThreadPool(2);

        CompletableFuture<Void> processOrder(int orderId) {
            return CompletableFuture.supplyAsync(() -> fetchOrder(orderId), ioExecutor)
                    .thenApplyAsync(this::calculatePrice, cpuExecutor)
                    .thenApplyAsync(this::saveOrder, ioExecutor)
                    .thenAccept(pricedOrder -> System.out.println("Order processed: " + pricedOrder));
        }

        Order fetchOrder(int id) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }

            return new Order(id);
        }

        PricedOrder calculatePrice(Order order) {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }

            return new PricedOrder(order.orderId, order.orderId * 10.0);
        }

        PricedOrder saveOrder(PricedOrder pricedOrder) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }

            return pricedOrder;
        }

        @Override
        public void close() {
            ioExecutor.close();
            cpuExecutor.close();
        }
    }

    record Order(int orderId) {
    }

    record PricedOrder(int orderId, double price) {
    }
}
