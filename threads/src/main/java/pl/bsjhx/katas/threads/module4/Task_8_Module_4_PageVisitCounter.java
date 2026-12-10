package pl.bsjhx.katas.threads.module4;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Task_8_Module_4_PageVisitCounter {

    private ConcurrentHashMap<String, Integer> visitCounts = new ConcurrentHashMap<>();

    public void recordVisit(String page) {
        visitCounts.merge(page, 1, Integer::sum);
    }

    public int getVisits(String page) {
        return visitCounts.getOrDefault(page, 0);
    }

    public Map<String, Integer> getAllVisits() {
        return new HashMap<>(visitCounts);
    }
}