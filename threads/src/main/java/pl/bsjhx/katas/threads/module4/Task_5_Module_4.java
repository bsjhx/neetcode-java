package pl.bsjhx.katas.threads.module4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Task_5_Module_4 {

    private static final int NUMBER_OF_TASKS = 10;
    private static final int NUMBER_OF_ITERATIONS = 100_000;

    public static void main(String[] args) throws InterruptedException {
        List<Thread> tasks = new ArrayList<>(NUMBER_OF_TASKS);
        var counter = new Counter();
        for (int i = 0; i < NUMBER_OF_TASKS; i++) {
            tasks.add(new Thread(createIncrementTask(NUMBER_OF_ITERATIONS, counter, false)));
            tasks.add(new Thread(createDecrementTask(NUMBER_OF_ITERATIONS, counter, false)));
        }

        tasks.forEach(Thread::start);
        for (Thread task : tasks) {
            task.join();
        }

        System.out.println("Expected counter value: " + 0);
        System.out.println("Actual counter value: " + counter.get());

    }

    private static Runnable createIncrementTask(int n, Counter counter, boolean debug) {
        return () -> {
            for (int i = 0; i < n; i++) {
                counter.increment();
                if (debug) {
                    System.out.printf("%s | iteration: %d | counter: %d%n", Thread.currentThread().getName(), i, counter.get());
                }
            }
        };
    }

    private static Runnable createDecrementTask(int n, Counter counter, boolean debug) {
        return () -> {
            for (int i = 0; i < n; i++) {
                counter.decrement();
                if (debug) {
                    System.out.printf("%s | iteration: %d | counter: %d%n", Thread.currentThread().getName(), i, counter.get());
                }
            }
        };
    }

    static class Counter {
        private final AtomicInteger counter = new AtomicInteger(0);

        public void increment() {
            counter.incrementAndGet();
        }

        public void decrement() {
            counter.decrementAndGet();
        }

        public int get() {
            return counter.get();
        }
    }
}
