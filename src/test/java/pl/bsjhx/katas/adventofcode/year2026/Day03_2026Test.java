package pl.bsjhx.katas.adventofcode.year2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day03_2026Test {

    @Test
    void calculatePartOne() throws Exception {
        var day = new Day03_2026();
        assertEquals(0, day.calculatePartOne("adventofcode2026/day3.txt"));
        assertEquals(5, day.calculatePartOne("adventofcode2026/day3b.txt"));
    }

    @Test
    void calculatePartTwo() throws Exception {
        var day = new Day03_2026();
        assertEquals(1, day.calculatePartTwo("adventofcode2026/day3.txt"));
        assertEquals(6, day.calculatePartTwo("adventofcode2026/day3b.txt"));
    }
}