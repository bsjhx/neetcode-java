package pl.bsjhx.katas.threads.module3.task;

import org.junit.jupiter.api.Test;
import pl.bsjhx.katas.threads.module4.task.Order;
import pl.bsjhx.katas.threads.module4.task.Producer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class ProducerTest {

    private static final long JOIN_TIMEOUT_MS = 10_000;
    private static final long SHORT_DELAY_MS = 20;
    private static final long LONG_DELAY_MS = 60_000;

    @Test
    void shouldProduceOrdersUntilLimitIsReached() throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(10);
        AtomicInteger counter = new AtomicInteger();

        Thread thread = new Thread(new Producer(queue, counter, 1, SHORT_DELAY_MS));
        thread.start();
        thread.join(JOIN_TIMEOUT_MS);

        assertThat(thread.isAlive()).isFalse();
        assertThat(queue).hasSize(1);
        assertThat(queue.peek().id()).isNotNull();
        assertThat(counter).hasValue(1);
    }

    @Test
    void shouldNotProduceAnythingWhenLimitAlreadyReached() throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(10);
        AtomicInteger counter = new AtomicInteger(5);

        Thread thread = new Thread(new Producer(queue, counter, 5, SHORT_DELAY_MS));
        thread.start();
        thread.join(JOIN_TIMEOUT_MS);

        assertThat(thread.isAlive()).isFalse();
        assertThat(queue).isEmpty();
        assertThat(counter).hasValue(5);
    }

    @Test
    void shouldNotExceedLimitWhenProducersShareCounter() throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(10);
        AtomicInteger counter = new AtomicInteger();
        int limit = 2;

        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            threads.add(new Thread(new Producer(queue, counter, limit, SHORT_DELAY_MS)));
        }
        threads.forEach(Thread::start);
        for (Thread thread : threads) {
            thread.join(JOIN_TIMEOUT_MS);
            assertThat(thread.isAlive()).isFalse();
        }

        assertThat(queue).hasSize(limit);
        assertThat(counter).hasValue(limit);
        assertThat(queue.stream().map(Order::id)).doesNotHaveDuplicates();
    }

    @Test
    void shouldStopWithoutProducingWhenInterruptedDuringSleep() throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(10);
        AtomicInteger counter = new AtomicInteger();
        AtomicBoolean interruptedAfterRun = new AtomicBoolean();
        Producer producer = new Producer(queue, counter, 5, LONG_DELAY_MS);

        Thread thread = new Thread(() -> {
            producer.run();
            interruptedAfterRun.set(Thread.currentThread().isInterrupted());
        });
        thread.start();
        thread.interrupt();
        thread.join(JOIN_TIMEOUT_MS);

        assertThat(thread.isAlive()).isFalse();
        assertThat(queue).isEmpty();
        assertThat(counter).hasValue(0);
        assertThat(interruptedAfterRun).isTrue();
    }

    @Test
    void shouldStillDeliverOrderAndRestoreInterruptFlagWhenInterruptedWhileQueueIsFull()
            throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(1);
        Order blocker = new Order(java.util.UUID.randomUUID());
        queue.add(blocker);
        AtomicInteger counter = new AtomicInteger();
        AtomicBoolean interruptedAfterRun = new AtomicBoolean();
        Producer producer = new Producer(queue, counter, 5, SHORT_DELAY_MS);

        Thread thread = new Thread(() -> {
            producer.run();
            interruptedAfterRun.set(Thread.currentThread().isInterrupted());
        });
        thread.start();

        // wait until the producer reserved a slot and is parked in queue.put()
        awaitBlockedInPut(thread, counter);
        thread.interrupt();

        // the order must not be lost: producer keeps retrying until there is room
        thread.join(500);
        assertThat(thread.isAlive()).isTrue();

        assertThat(queue.take()).isEqualTo(blocker);
        thread.join(JOIN_TIMEOUT_MS);

        assertThat(thread.isAlive()).isFalse();
        assertThat(queue).hasSize(1);
        assertThat(counter).hasValue(1);
        assertThat(interruptedAfterRun).isTrue();
    }

    private static void awaitBlockedInPut(Thread thread, AtomicInteger counter) throws InterruptedException {
        long deadline = System.currentTimeMillis() + JOIN_TIMEOUT_MS;
        while (System.currentTimeMillis() < deadline) {
            if (counter.get() == 1 && thread.getState() == Thread.State.WAITING) {
                return;
            }
            Thread.sleep(20);
        }
        throw new AssertionError("Producer did not block on a full queue in time");
    }
}
