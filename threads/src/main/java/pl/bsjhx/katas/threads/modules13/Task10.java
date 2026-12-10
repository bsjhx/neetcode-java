package pl.bsjhx.katas.threads.modules13;

import java.util.concurrent.Executors;

public class Task10 {

    public static void main(String[] args) throws InterruptedException {
        try (var scheduledExecutorService = Executors.newScheduledThreadPool(2)) {
            scheduledExecutorService.schedule(
                    () -> System.out.println("Task 1 executed after 2 seconds"),
                    2,
                    java.util.concurrent.TimeUnit.SECONDS
            );

            scheduledExecutorService.scheduleAtFixedRate(
                    () -> System.out.println("Task 2 executed every 3 seconds"),
                    0,
                    3,
                    java.util.concurrent.TimeUnit.SECONDS
            );

            scheduledExecutorService.schedule(
                    scheduledExecutorService::shutdown,
                    12,
                    java.util.concurrent.TimeUnit.SECONDS
            );
        }
    }
}
