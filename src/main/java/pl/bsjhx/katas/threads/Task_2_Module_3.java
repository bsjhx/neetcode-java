package pl.bsjhx.katas.threads;

import java.sql.SQLOutput;
import java.util.concurrent.locks.ReentrantLock;

public class Task_2_Module_3 {

    public static void main(String[] args) {
        var lock = new ReentrantLock();

        var t1 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread 1 acquired the lock.");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
                System.out.println("Thread 1 released the lock.");
            }
        });

        var t2 = new Thread(() -> {
            try {
                Thread.sleep(1000);
                if (lock.tryLock(2, java.util.concurrent.TimeUnit.SECONDS)) {
                    try {
                        System.out.println("Lock acquired");
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Could not acquire lock");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();

    }
}
