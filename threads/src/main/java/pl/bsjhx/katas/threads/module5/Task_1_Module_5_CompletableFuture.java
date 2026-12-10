package pl.bsjhx.katas.threads.module5;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class Task_1_Module_5_CompletableFuture {

    public static void main(String[] args) {
        long begin = System.nanoTime();
        Set<CompletableFuture<Integer>> futures = Set.of(
                CompletableFuture.supplyAsync(getTask(10, 1000)),
                CompletableFuture.supplyAsync(getTask(20, 2000)),
                CompletableFuture.supplyAsync(getTask(30, 3000))
        );

        int sum = 0;
        for (CompletableFuture<Integer> future : futures) {
            sum +=  future.join();
        }
        long end = System.nanoTime();

        System.out.println("Sum of results: " + sum);
        System.out.println("Time taken: " + (end - begin) / 1_000_000 + " ms");

    }

    private static Supplier<Integer> getTask(int value, long time) {
        return () -> {
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return value;
        };
    }
}
