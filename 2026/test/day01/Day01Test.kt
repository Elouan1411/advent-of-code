package day01

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import utils.readInputInt

class Day01Test {
    @Test
    fun example1() {
        assertEquals(186276, part1(readInputInt("test/day01/inputs/example.txt")))
    }

    @Test
    fun part2() {
        assertEquals(193050, part2(readInputInt("test/day01/inputs/example.txt")))
    }

}