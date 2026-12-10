
package pl.bsjhx.katas.threads.module4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.*;

public class Task_11_Module_4_CyclicBarrier {

    private static final int NUMBER_OF_TASKS = 3;
    private static final int NUMBER_OF_ROUNDS = 5;
    private static final int BARRIER_TIMEOUT_SECONDS = 10;

    public static void main(String[] args) {
        Map<Integer, Integer> results = new ConcurrentHashMap<>();
        var barrier = new CyclicBarrier(
                NUMBER_OF_TASKS,
                getBarrierAction(results)
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(NUMBER_OF_TASKS);

        CompletionService<Void> completionService =
                new ExecutorCompletionService<>(executor);

        List<Future<Void>> futures = new ArrayList<>();

        try {
            Random random = new Random();

            for (int i = 0; i < NUMBER_OF_TASKS; i++) {
                futures.add(completionService.submit(
                        getTask(random, results, i, barrier)
                ));
            }

            // Odbieramy wszystkie zadania w kolejności zakończenia.
            for (int i = 0; i < NUMBER_OF_TASKS; i++) {
                completionService.take().get();
            }

        } catch (InterruptedException e) {
            cancelAll(futures);
            Thread.currentThread().interrupt();

        } catch (ExecutionException e) {
            System.err.println("Task failed: " + e.getCause());
            cancelAll(futures);

        } finally {
            executor.shutdownNow();

            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    System.err.println("Executor did not terminate");
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }

    private static Callable<Void> getTask(
            Random random,
            Map<Integer, Integer> results,
            int id,
            CyclicBarrier barrier
    ) {
        return () -> {
            for (int round = 0; round < NUMBER_OF_ROUNDS; round++) {

                // Symulacja obliczeń o różnym czasie wykonania.
                Thread.sleep(random.nextInt(1000, 3000));

                int value = random.nextInt(0, 100);

                System.out.printf(
                        "Round: %d | Thread: %d | Value: %d%n",
                        round, id, value
                );

                results.put(id, value);

                // Uczestnik czeka na pozostałe taski.
                barrier.await(
                        BARRIER_TIMEOUT_SECONDS,
                        TimeUnit.SECONDS
                );
            }

            return null;
        };
    }

    private static Runnable getBarrierAction(
            Map<Integer, Integer> results
    ) {
        return () -> {
            int sum = results.values()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            System.out.printf(
                    "All threads reached barrier. Sum: %d%n",
                    sum
            );

            results.clear();
        };
    }

    private static void cancelAll(List<Future<Void>> futures) {
        for (Future<Void> future : futures) {
            future.cancel(true);
        }
    }
}
