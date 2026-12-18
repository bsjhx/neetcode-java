package pl.bsjhx.katas.threads.module5;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task_3_Module_5_CompletableFuture4_ExceptionsHandling {

    public static void main(String[] args) {
        System.out.println("Fetching product details...");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        Service service = new Service(executor);
        CompletableFuture<ProductDetails> productDetailsFuture = service.getProductDetails();

        productDetailsFuture.thenAccept(productDetails -> {
            System.out.println("Product Details: " + productDetails);
        }).exceptionally(exception -> {
            System.err.println("Failed to fetch product details: " + exception.getMessage());
            return null;
        }).thenRun(executor::shutdown);

    }

    private static class Service {

        private final ExecutorService executor;

        Service(ExecutorService executor) {
            this.executor = executor;
        }

        CompletableFuture<ProductDetails> getProductDetails() {
            CompletableFuture<BigDecimal> priceFuture = getPrice(false);
            CompletableFuture<Integer> stockFuture = getStock(false);
            CompletableFuture<Double> ratingFuture = getRating(true);

            return priceFuture.thenCompose(price ->
                    stockFuture.thenCombine(ratingFuture, (stock, rating) ->
                            new ProductDetails(price, stock, rating)));
        }

        private CompletableFuture<BigDecimal> getPrice(boolean shouldFail) {
            return CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        if (shouldFail) {
                            throw new RuntimeException("Price service failed");
                        }
                        return BigDecimal.valueOf(100);
                    }, executor)
                    .whenComplete((result, exception) -> {
                        if (exception != null) {
                            System.err.println("Error fetching price: " + exception.getMessage());
                        } else {
                            System.out.println("Fetched price: " + result);
                        }
                    });
        }

        private CompletableFuture<Integer> getStock(boolean shouldFail) {
            return CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        if (shouldFail) {
                            throw new RuntimeException("Stock service failed");
                        }
                        return 15;
                    }, executor)
                    .exceptionally((exception) -> {
                        System.err.println("Error fetching stock: " + exception.getMessage());
                        return 0;
                    });
        }

        private CompletableFuture<Double> getRating(boolean shouldFail) {
            return CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        if (shouldFail) {
                            throw new RuntimeException("Rating service failed");
                        }
                        return 4.5;
                    }, executor)
                    .exceptionally((exception) -> {
                        System.err.println("Error fetching rating: " + exception.getMessage());
                        return -1.0;
                    });
        }
    }

    record ProductDetails(
            BigDecimal price,
            int stock,
            double rating
    ) {
    }
}
