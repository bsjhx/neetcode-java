package pl.bsjhx.katas.threads.module4.task;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;

public class Consumer implements Runnable {

    private final BlockingQueue<Order> orderQueue;
    private final CountDownLatch latch;

    public Consumer(BlockingQueue<Order> orderQueue, CountDownLatch latch) {
        this.orderQueue = orderQueue;
        this.latch = latch;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Order order = orderQueue.take();
                System.out.println("Order consumed: " + order.id());
                latch.countDown();
            } catch (InterruptedException e) {
                System.out.println("Consumer thread interrupted. Exiting.");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

}
