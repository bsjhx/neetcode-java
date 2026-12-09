package pl.bsjhx.katas.threads.module3.task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();

        var producerExecutor = Executors.newFixedThreadPool(
                Configuration.PRODUCERS_NUMBER);

        var consumerExecutor = Executors.newFixedThreadPool(
                Configuration.CONSUMERS_NUMBER);

        List<Future<?>> producers = new ArrayList<>(
                Configuration.PRODUCERS_NUMBER);

        boolean interrupted = false;

        try {
            for (int i = 0; i < Configuration.CONSUMERS_NUMBER; i++) {
                consumerExecutor.submit(new Consumer(
                        configuration.getOrderQueue(),
                        configuration.getLatch()));
            }

            for (int i = 0; i < Configuration.PRODUCERS_NUMBER; i++) {
                producers.add(producerExecutor.submit(new Producer(
                        configuration.getOrderQueue(),
                        configuration.getCounter(),
                        Configuration.ORDERS_LIMIT,
                        1000)));
            }

            for (Future<?> producer : producers) {
                producer.get();
            }

        } catch (ExecutionException e) {
            System.err.println("Producer failed: " + e.getCause());
        } catch (InterruptedException e) {
            interrupted = true;
        } finally {
            // Stop producers and wait for their termination.
            producerExecutor.shutdownNow();
            producerExecutor.close();

            // Adjust latch for orders that were never produced.
            int notProduced = Configuration.ORDERS_LIMIT
                    - configuration.getCounter().get();

            for (int i = 0; i < notProduced; i++) {
                configuration.getLatch().countDown();
            }

            // Wait until all produced orders are processed.
            while (true) {
                try {
                    configuration.getLatch().await();
                    break;
                } catch (InterruptedException e) {
                    interrupted = true;
                }
            }

            System.out.println("All produced orders have been processed.");

            // Stop consumers only after processing all orders.
            consumerExecutor.shutdownNow();
            consumerExecutor.close();

            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
}