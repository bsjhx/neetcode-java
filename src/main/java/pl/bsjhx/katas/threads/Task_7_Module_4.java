package pl.bsjhx.katas.threads;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Task_7_Module_4 {

    static class Order {

        private final AtomicReference<OrderStatus> status =
                new AtomicReference<>(OrderStatus.CREATED);

        boolean pay() {
            return status.compareAndSet(OrderStatus.CREATED, OrderStatus.PAID);
        }

        boolean cancel() {
            while (true) {
                var curr = status.get();
                if (curr == OrderStatus.SHIPPED || curr == OrderStatus.CANCELLED) {
                    return false;
                }
                if (curr == OrderStatus.CREATED || curr == OrderStatus.PAID) {
                    if (status.compareAndSet(curr, OrderStatus.CANCELLED)) {
                        return true;
                    }
                }
            }
        }
    }

    enum OrderStatus {
        CREATED,
        PAID,
        SHIPPED,
        CANCELLED
    }
}
