package pl.bsjhx.katas.threads.module4;

import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Task_12_Module_4_LimitedService_Semaphore {

    public static void main(String[] args) {
        var executor = Executors.newFixedThreadPool(3);
        var limitedService = new LimitedService(2);

        for (int i = 0; i < 10; i++) {
            int temp = i;
            executor.submit(() -> {
                limitedService.execute(temp + 1);
            });
        }

        executor.close();
    }

    static class LimitedService {

        private final Semaphore semaphore;

        public LimitedService(int permits) {
            semaphore = new Semaphore(permits);
        }

        public void execute(int id) {
            try {
                semaphore.acquire();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            try {
                System.out.println(Thread.currentThread().getName() + " is executing the service for id: " + id);
                System.out.println("Available permits: " + semaphore.availablePermits());
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Error while executing the service: " + e.getMessage());
            } finally {
                semaphore.release();
                System.out.println("Released permit for id: " + id);
            }
        }
    }
}
