package pl.bsjhx.katas.threads.module5;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;

import static java.util.concurrent.Executors.*;

public class Task_3_Module_5_CompletableFuture3_AllAny {

    public static void main(String[] args) throws Exception {
        CompletableFuture<List<Offer>> allOffersFuture;
        CompletableFuture<Offer> cheapestOfferFuture;
        CompletableFuture<Offer> fastestOfferFuture;

        try (var offerService = new OfferService()) {

            allOffersFuture = offerService.getAllOffers();
            allOffersFuture.thenAccept(offers -> System.out.println("All offers: " + offers));

            cheapestOfferFuture = offerService.getCheapestOffer();
            cheapestOfferFuture.thenAccept(offer -> System.out.println("Cheapest offer: " + offer));

            fastestOfferFuture = offerService.getFastestOffer();
            fastestOfferFuture.thenAccept(offer -> System.out.println("Fastest offer: " + offer));
        }

    }

    private static class OfferService implements AutoCloseable {

        private final ExecutorService executorService = newFixedThreadPool(4);

        private final List<Supplier<Offer>> sources = List.of(
                getTask("Allegro", 120, 3000),
                () -> {
                    throw new RuntimeException("Failed to fetch offer from Amazon");
                },
                getTask("Decathlon", 100, 2000),
                getTask("Alibaba", 110, 4000)
        );

        private static Supplier<Offer> getTask(String name, int price, int delay) {
            return () -> {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(e);
                }
                return new Offer(name, new BigDecimal(price));
            };
        }

        CompletableFuture<List<Offer>> getAllOffers() {
            List<CompletableFuture<Offer>> fs = sources.stream().map(supplier -> CompletableFuture.supplyAsync(supplier, executorService)).toList();
            return CompletableFuture.allOf(fs.toArray(CompletableFuture[]::new))
                    .thenApply(v -> fs.stream()
                            .map(CompletableFuture::join)
                            .toList());
        }

        CompletableFuture<Offer> getCheapestOffer() {
            return getAllOffers().thenApply(v -> v.stream()
                    .min(Comparator.comparing(Offer::price))
                    .orElseThrow());
        }

        CompletableFuture<Offer> getFastestOffer() {
            List<CompletableFuture<Offer>> fs = sources.stream().map(supplier -> CompletableFuture.supplyAsync(supplier, executorService)).toList();
            return CompletableFuture.anyOf(fs.toArray(CompletableFuture[]::new))
                    .thenApply(o -> (Offer) o);
        }

        @Override
        public void close() throws Exception {
            executorService.close();
        }
    }

    record Offer(String shop, BigDecimal price) {
    }
}
