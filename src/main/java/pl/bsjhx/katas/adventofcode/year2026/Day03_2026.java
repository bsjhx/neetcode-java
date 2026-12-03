package pl.bsjhx.katas.adventofcode.year2026;

import pl.bsjhx.katas.adventofcode.common.Adventable;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day03_2026 implements Adventable {

    @Override
    public long calculatePartOne(String path) throws Exception {
        List<List<String>> map = readFromFile(path);
        int c = 0;
        for (int i = 0; i < map.size(); i++) {
            for (int j = 0; j < map.getFirst().size(); j++) {
                if (map.get(i).get(j).equals("#")) {
                    int l = 1;
                    while (i + l < map.size() && j + l < map.getFirst().size()) {
                        if (map.get(i + l).get(j + l).equals("#")
                                && map.get(i).get(j + l).equals("#")
                                && map.get(i + l).get(j).equals("#")
                        ) {
                            c++;
                        }
                        l++;
                    }

                }
            }
        }
        return c;
    }

    @Override
    public long calculatePartTwo(String path) throws Exception {
        return 0;
    }

    private List<List<String>> readFromFile(String path) throws Exception {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        try (InputStream is = classloader.getResourceAsStream(path);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            List<List<String>> map = new ArrayList<>();

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("");
                map.add(Arrays.stream(parts).toList());
            }

            return map;
        }
    }
}
