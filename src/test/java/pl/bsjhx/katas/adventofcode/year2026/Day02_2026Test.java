package pl.bsjhx.katas.adventofcode.year2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class Day02_2026Test {

    @Test
    void calculatePartOne() throws Exception {
        var d = new Day02_2026();
        assertEquals(16, d.calculatePartOne("adventofcode2026/day1.txt"));
    }

    @Test
    void calculatePartTwo() throws Exception {
        var d = new Day02_2026();
        assertEquals(32, d.calculatePartTwo("adventofcode2026/day1.txt"));
    }
}