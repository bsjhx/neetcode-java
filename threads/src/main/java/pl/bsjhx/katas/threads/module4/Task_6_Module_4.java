package pl.bsjhx.katas.threads.module4;

import java.util.concurrent.atomic.AtomicInteger;

public class Task_6_Module_4 {

    private final AtomicInteger availableSlots = new AtomicInteger(1);

    public static void main(String[] args) {

    }

    boolean reserveSlot() {
        while (true) {
            int current = availableSlots.get();

            if (current <= 0) {
                return false;
            }

            if (availableSlots.compareAndSet(current, current - 1)) {
                return true;
            }
        }
    }
}
