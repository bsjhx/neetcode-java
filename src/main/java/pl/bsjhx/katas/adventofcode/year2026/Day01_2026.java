package pl.bsjhx.katas.adventofcode.year2026;

import pl.bsjhx.katas.adventofcode.Advent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

public class Day01_2026 implements Advent {

    @Override
    public long calculatePartOne() throws IOException {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream is = classloader.getResourceAsStream("adventofcode2026/day1.txt");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            Map<Integer, Integer> map = new HashMap<>();

            String line;
            while ((line = reader.readLine()) != null) {
                var n = Integer.parseInt(line);
                map.merge(n, 1, Integer::sum);
            }

            return map.entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .reduce(1, (a, b) -> a * b);
        }
    }

    @Override
    public long calculatePartTwo() throws IOException {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream is = classloader.getResourceAsStream("adventofcode2026/day1.txt");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            Map<Integer, Integer> map = new HashMap<>();

            String line;
            while ((line = reader.readLine()) != null) {
                var n = Integer.parseInt(line);
                map.merge(n, 1, Integer::sum);
            }

            return map.entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .skip(map.size() - 3)
                    .map(Map.Entry::getKey)
                    .reduce(1, (a, b) -> a * b);
        }
    }
}
