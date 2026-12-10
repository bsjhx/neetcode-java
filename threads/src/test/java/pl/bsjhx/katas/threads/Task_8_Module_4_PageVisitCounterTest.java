package pl.bsjhx.katas.threads;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.bsjhx.katas.threads.module4.Task_8_Module_4_PageVisitCounter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

class Task_8_Module_4_PageVisitCounterTest {

    @Test
    void should_work() {
        var visit = new Task_8_Module_4_PageVisitCounter();
        List<Future<?>> futures = new ArrayList<>();

        try (ExecutorService executorService = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 10; i++) {
                futures.add(executorService.submit(() -> {
                    for (int j = 0; j < 1000; j++) {
                        visit.recordVisit("page%d".formatted(j % 2 + 1));
                        visit.recordVisit("page%d".formatted(1));
                    }
                }));
            }
        }

        futures.forEach(f -> {;
            try {
                f.get();
            } catch (Exception e) {
                Assertions.fail("Task failed", e);
            }
        });

        assertEquals(10000 + 5000, visit.getVisits("page1"));
        assertEquals(5000, visit.getVisits("page2"));
    }
}