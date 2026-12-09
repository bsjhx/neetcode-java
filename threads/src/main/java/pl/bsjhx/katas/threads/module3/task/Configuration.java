package pl.bsjhx.katas.threads.module3.task;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class Configuration {

    public static final int QUEUE_CAPACITY = 10;
    public static final int ORDERS_LIMIT = 100;
    public static final int PRODUCERS_NUMBER = 3;
    public static final int CONSUMERS_NUMBER = 4;
    public static final int ALL_THREADS_NUMBER = PRODUCERS_NUMBER + CONSUMERS_NUMBER;

    private final BlockingQueue<Order> orderQueue = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

    private final AtomicInteger counter = new AtomicInteger(0);

    private final CountDownLatch latch = new CountDownLatch(ORDERS_LIMIT);

    public BlockingQueue<Order> getOrderQueue() {
        return orderQueue;
    }

    public AtomicInteger getCounter() {
        return counter;
    }

    public CountDownLatch getLatch() {
        return latch;
    }
}
