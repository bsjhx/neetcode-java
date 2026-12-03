package pl.bsjhx.katas.adventofcode.year2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class Day02_2026Test {

    @Test
    void calculatePartOne() throws IOException {
        var d = new Day02_2026();
        assertEquals(16, d.calculatePartOne());
    }

    @Test
    void calculatePartTwo() throws IOException {
        var d = new Day02_2026();
        assertEquals(32, d.calculatePartTwo());
    }
}