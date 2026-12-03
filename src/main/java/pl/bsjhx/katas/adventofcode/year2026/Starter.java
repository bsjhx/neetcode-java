package pl.bsjhx.katas.adventofcode.year2026;

import pl.bsjhx.katas.adventofcode.common.Adventable;

import java.util.ArrayList;
import java.util.List;

public class Starter {

    private static final String PATH_TEMPLATE = "adventofcode2026/day%d.txt";

    public static void main(String[] args) throws Exception {
        List<Adventable> days = new ArrayList<>(12);
        days.add(new Day01_2026());
        days.add(new Day02_2026());
        days.add(new Day03_2026());

        for (int i = 0; i < days.size(); i++) {
            System.out.printf("Day %s, part 1 result: %s%n", i + 1, days.get(i).calculatePartOne(PATH_TEMPLATE.formatted(i + 1)));
            System.out.printf("Day %s, part 2 result: %s%n", i + 1, days.get(i).calculatePartTwo(PATH_TEMPLATE.formatted(i + 1)));
        }
    }
}
