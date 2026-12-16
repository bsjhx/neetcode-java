package pl.bsjhx.katas.threads.module5;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task_3_Module_5_CompletableFuture2_ThenCombine {

    public static void main(String[] args) throws Exception {
        CompletableFuture<BigDecimal> totalPriceFuture;
        try (var calculator = new OrderPriceCalculator()) {
            totalPriceFuture = calculator.calculateTotalPrice();
        }
        System.out.println("Calculating total price...");
        System.out.println("Total price: " + totalPriceFuture.join());

        var executor = Executors.newFixedThreadPool(2);

        CompletableFuture.supplyAsync(() -> {
            System.out.println(Thread.currentThread().getName());
            return 100;
        }, executor).thenApplyAsync(value -> {
            System.out.println(Thread.currentThread().getName());
            return value * 2;
        }).join();

        executor.shutdown();
    }

    private static class OrderPriceCalculator implements AutoCloseable {

        private final ExecutorService executorService = Executors.newFixedThreadPool(2);

        CompletableFuture<BigDecimal> getProductPrice() {
            return CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            throw new RuntimeException(e);
                        }

                        return new BigDecimal(100);
                    },
                    executorService
            );
        }

        CompletableFuture<BigDecimal> getShippingCost() {
            return CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            throw new RuntimeException(e);
                        }

                        return new BigDecimal(15);
                    },
                    executorService
            );
        }

        CompletableFuture<BigDecimal> calculateTotalPrice() {
            CompletableFuture<BigDecimal> productPriceFuture = getProductPrice();
            CompletableFuture<BigDecimal> shippingCostFuture = getShippingCost();

            return productPriceFuture.thenCombine(
                    shippingCostFuture,
                    BigDecimal::add
            );
        }

        @Override
        public void close() throws Exception {
            executorService.close();
        }
    }
}
