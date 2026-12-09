package pl.bsjhx.katas.threads.module3.task;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.UUID.randomUUID;

public class Producer implements Runnable {

    private final BlockingQueue<Order> orderQueue;

    private final AtomicInteger counter;

    private final int limit;

    private final long timeout;

    public Producer(BlockingQueue<Order> orderQueue, AtomicInteger counter, int limit, long timeout) {
        this.orderQueue = orderQueue;
        this.counter = counter;
        this.limit = limit;
        this.timeout = timeout;
    }

    @Override
    public void run() {
        boolean interrupted = false;

        while (true) {
            try {
                Thread.sleep(timeout);
            } catch (InterruptedException e) {
                System.err.println("Producer thread interrupted during sleep.");
                Thread.currentThread().interrupt();
                return;
            }

            Order order = null;
            try {
                if (!tryReserveOrderSlot()) {
                    System.err.println("Producer thread cannot produce more orders. Limit reached.");
                    return;
                }
                order = new Order(randomUUID());
                System.out.println("Order produced: " + order.id());
                orderQueue.put(order);
                System.out.println("Order added to queue: " + order.id());
            } catch (InterruptedException e) {
                System.err.printf("Producer thread interrupted while adding order to queue. [Order: %s]%n", order);
                interrupted = true;

                while (true) {
                    try {
                        orderQueue.put(order);
                        System.out.println("Order added to queue after interruption: " + order.id());
                        break;
                    } catch (InterruptedException ex) {
                        System.err.printf("Producer thread interrupted again while adding order to queue. [Order: %s]%n", order);
                    }
                }
            }

            if (interrupted) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private boolean tryReserveOrderSlot() {
        while (true) {
            int currentCount = counter.get();

            if (currentCount >= limit) {
                return false;
            }

            if (counter.compareAndSet(currentCount, currentCount + 1)) {
                return true;
            }
        }
    }
}
