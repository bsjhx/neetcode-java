package pl.bsjhx.katas.threads.module4;

import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;

public class Task_10_Module_4_CountDownLatch {

    public static void main(String[] args) {
        var latch = new CountDownLatch(5);
        int[] results = new int[5];

        try (var executor = Executors.newFixedThreadPool(3)) {
            for (int i = 0; i < 5; i++) {
                int finalI = i;
                executor.submit(() -> {
                    try {
                        Thread.sleep(new Random().nextInt(1000, 5000));
                        results[finalI] = finalI;
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        latch.countDown();
                    }
                });
            }

            latch.await();
            System.out.println("All tasks completed. Results: ");
            for (int result : results) {
                System.out.println(result);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
