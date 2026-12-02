package pl.bsjhx.katas.adventofcode.year2026;

import pl.bsjhx.katas.adventofcode.Advent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Starter {
    public static void main(String[] args) throws IOException {
        List<Advent> days = new ArrayList<>(12);
        days.add(new Day01_2026());
        days.add(new Day02_2026());

        for (int i = 0; i < days.size(); i++) {
            System.out.printf("Day %s, part 1 result: %s%n", i + 1, days.get(i).calculatePartOne());
            System.out.printf("Day %s, part 2 result: %s%n", i + 1, days.get(i).calculatePartTwo());
        }
    }
}
