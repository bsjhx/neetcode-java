package pl.bsjhx.katas.adventofcode.year2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class Day01_2026Test {

    @Test
    void calculatePartOne() throws IOException {
        var day01 = new Day01_2026();
        assertEquals(186276, day01.calculatePartOne());
    }

    @Test
    void calculatePartTwo() throws IOException  {
        var day01 = new Day01_2026();
        assertEquals(193050, day01.calculatePartTwo());
    }
}