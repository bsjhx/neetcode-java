package pl.bsjhx.katas.threads.modules13;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Task_4_Module_3 {

    public static void main(String[] args) throws InterruptedException {
        try (ExecutorService executorService = Executors.newFixedThreadPool(8)) {
            var shared = new SharedData();
            var r = new Random(2137);
            for (int i = 0; i < 3; i++) {
                executorService.submit(() -> shared.put(r.nextInt(20), r.nextInt(10)));
            }

            for (int i = 0; i < 5; i++) {
                executorService.submit(() -> {
                    var k = r.nextInt(20);
                    System.out.printf("For key %d value is %d%n", k, shared.get(k));
                    System.out.println("All data: " + shared.getAll());
                });
            }
        }
    }

    static class SharedData {
        private Map<Integer, Integer> data = new HashMap<>();
        private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

        void put(Integer key, Integer value) {
            lock.writeLock().lock();
            try {
                data.put(key, value);
            } finally {
                lock.writeLock().unlock();
            }
        }

        Integer get(Integer key) {
            lock.readLock().lock();
            try {
                return data.get(key);
            } finally {
                lock.readLock().unlock();
            }
        }

        Map<Integer, Integer> getAll() {
            lock.readLock().lock();
            try {
                return new HashMap<>(data);
            } finally {
                lock.readLock().unlock();
            }
        }
    }
}
