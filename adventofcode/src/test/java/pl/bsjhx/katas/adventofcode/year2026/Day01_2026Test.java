package pl.bsjhx.katas.adventofcode.year2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class Day01_2026Test {

    @Test
    void calculatePartOne() throws Exception {
        var day01 = new Day01_2026();
        assertEquals(186276, day01.calculatePartOne("adventofcode2026/day1.txt"));
    }

    @Test
    void calculatePartTwo() throws Exception  {
        var day01 = new Day01_2026();
        assertEquals(193050, day01.calculatePartTwo("adventofcode2026/day1.txt"));
    }
}