package pl.bsjhx.katas.adventofcode.year2026;

import pl.bsjhx.katas.adventofcode.common.Advent;
import pl.bsjhx.katas.adventofcode.common.Adventable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

public class Day02_2026 implements Adventable {

    @Override
    public long calculatePartOne(String path) throws Exception {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream is = classloader.getResourceAsStream(path);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            line = reader.readLine();

            List<Character> map = List.of('r', 'o', 'y', 'g', 'b', 'v');
            int mapPos = 1;

            int pos = 0;
            int counter = 0;

            while (pos < line.length()) {
                counter++;
                char curr = line.charAt(pos);
                if (curr == map.get(mapPos)) {
                    pos++;
                }
                mapPos++;
                if (mapPos == map.size()) {
                    mapPos = 0;
                }

            }

            return counter;
        }
    }

    @Override
    public long calculatePartTwo(String path) throws Exception {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream is = classloader.getResourceAsStream(path);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            line = reader.readLine();
            Map<String, Integer> prio = Map.of(
                    "r", 0,
                    "v", 1,
                    "b", 2,
                    "g", 3,
                    "y", 4,
                    "o", 5
            );
            line = Arrays.stream(line.split(""))
                    .sorted(Comparator.comparingInt(prio::get))
                    .collect(Collectors.joining());

            List<Character> map = List.of('r', 'o', 'y', 'g', 'b', 'v');
            int mapPos = 1;

            int pos = 0;
            int counter = 0;

            while (pos < line.length()) {
                counter++;
                char curr = line.charAt(pos);
                if (curr == map.get(mapPos)) {
                    pos++;
                }
                mapPos++;
                if (mapPos == map.size()) {
                    mapPos = 0;
                }

            }

            return counter;
        }
    }
}
