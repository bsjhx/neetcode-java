package pl.bsjhx.katas.threads.module5;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task_2_Module_5_CompletableFuture2_ThenApplyCompose {

    static ExecutorService executor = Executors.newSingleThreadExecutor();

    public static void main(String[] args) {
        try {
            var res = new Task_2_Module_5_CompletableFuture2_ThenApplyCompose();
            System.out.println(res.calculateOrderTotal(1).join());
        } finally {
            executor.shutdown();
        }
    }

    CompletableFuture<BigDecimal> calculateOrderTotal(long orderId) {
        return getOrder(orderId)
                .thenCompose(order -> getOrderItems(order.id()))
                .thenApply(orderItems ->
                        orderItems.stream()
                                .map(o -> o.price().multiply(BigDecimal.valueOf(o.quantity())))
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                );
    }

    CompletableFuture<Order> getOrder(long orderId) {
        return CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Order completing interrupted", e);
                    }

                    return new Order(1);
                },
                executor
        );
    }

    CompletableFuture<List<OrderItem>> getOrderItems(long orderId) {
        return CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Order items completing interrupted", e);
                    }

                    return List.of(
                            new OrderItem("Item 1", BigDecimal.valueOf(10.0), 2),
                            new OrderItem("Item 2", BigDecimal.valueOf(20.0), 1)
                    );
                },
                executor
        );
    }

    record Order(long id) {
    }

    record OrderItem(String name, BigDecimal price, int quantity) {
    }
}
