package pl.bsjhx.katas.threads.modules13;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class Task_1_Module_3 {

    private static final int NUMBER_OF_TASKS = 10;
    private static final int NUMBER_OF_ITERATIONS = 100_000;

    public static void main(String[] args) throws InterruptedException {
        List<Thread> tasks = new ArrayList<>(NUMBER_OF_TASKS);
        var counter = new Counter();
        for (int i = 0; i < NUMBER_OF_TASKS; i++) {
            tasks.add(new Thread(createTask(NUMBER_OF_ITERATIONS, counter, false)));
        }

        tasks.forEach(Thread::start);
        for (Thread task : tasks) {
            task.join();
        }

        System.out.println("Expected counter value: " + (NUMBER_OF_TASKS * NUMBER_OF_ITERATIONS));
        System.out.println("Actual counter value: " + counter.getValue());
        System.out.println("Difference: " + (NUMBER_OF_TASKS * NUMBER_OF_ITERATIONS - counter.getValue()));

    }

    private static Runnable createTask(int n, Counter counter, boolean debug) {
        return () -> {
            for (int i = 0; i < n; i++) {
                counter.increment();
                if (debug) {
                    System.out.printf("%s | iteration: %d | counter: %d%n", Thread.currentThread().getName(), i, counter.getValue());
                }
            }
        };
    }

    static class Counter {

        private int value = 0;

        private final ReentrantLock lock = new ReentrantLock();

        public void increment() {
            lock.lock();
            try {
                value++;
            } finally {
                lock.unlock();
            }
        }

        public int getValue() {
            lock.lock();
            try {
                return value;
            } finally {
                lock.unlock();
            }
        }
    }
}
