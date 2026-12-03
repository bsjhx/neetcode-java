package pl.bsjhx.katas.adventofcode.common;

import java.util.List;

public interface Adventable {

    default long calculatePartOne(String path) throws Exception {
        return 0;
    }

    default long calculatePartTwo(String path) throws Exception {
        return 0;
    }

    static boolean isInMap(Integer i, Integer j, final List<List<String>> map) {
        return i >= 0 && j >= 0 && i < map.size() && j < map.getFirst().size();
    }
}
