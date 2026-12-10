package pl.bsjhx.katas.threads.module4;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;

public class Task_9_Module_4_BlockingQueue {

    public static void main(String[] args) {
        BlockingQueue<Value> queue = new ArrayBlockingQueue<>(3);

        try (var executor = Executors.newFixedThreadPool(3)) {

            executor.submit(producer(queue));
            executor.submit(consumer(queue));
            executor.submit(consumer(queue));

        }

    }

    private static Runnable consumer(BlockingQueue<Value> queue) {
        return () -> {
            try {
                Value take;
                while (!(take = queue.take()).isLastOne()) {
                    System.out.println("Consumer consumed: " + take.value);
                }
                System.out.println("Consumer finished");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
    }

    private static Runnable producer(BlockingQueue<Value> queue) {
        return () -> {
            boolean interrupted = false;
            try {
                for (int i = 0; i < 10; i++) {
                    queue.put(Value.of(i));
                }
            } catch (InterruptedException e) {
                interrupted = true;
            } finally {
                int i = 0;

                while (true) {

                    try {
                        queue.put(Value.lastOne());
                        i++;
                        if (i == 2) {
                            break;
                        }
                    } catch (InterruptedException e) {
                        interrupted = true;
                    }
                }
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
        };
    }

    static class Value {
        private final int value;

        private Value(int value) {
            this.value = value;
        }

        static Value of(int value) {
            return new Value(value);
        }

        static Value lastOne() {
            return new Value(-1);
        }

        boolean isLastOne() {
            return value == -1;
        }

    }
}
