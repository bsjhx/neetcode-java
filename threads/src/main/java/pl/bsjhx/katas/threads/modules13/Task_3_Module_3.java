package pl.bsjhx.katas.threads.modules13;

import java.util.concurrent.locks.ReentrantLock;

public class Task_3_Module_3 {

    public static void main(String[] args) throws InterruptedException {
        var lock = new ReentrantLock();

        var t1 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread 1 acquired the lock.");
                Thread.sleep(10_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
                System.out.println("Thread 1 released the lock.");
            }
        });

        var t2 = new Thread(() -> {
            try {
                lock.lockInterruptibly();
                try {
                    System.out.println("Lock acquired");
                } finally {
                    lock.unlock();
                }

            } catch (InterruptedException e) {
                System.out.println("Thread 2 was interrupted while waiting for the lock.");
                Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();

        Thread.sleep(2000);
        t2.interrupt();

    }
}
