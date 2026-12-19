package day06

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import utils.readInputListString

class Day06Test {
    @Test
    fun part1() {
        val input = readInputListString("test/day06/inputs/example.txt")
        assertEquals(6, part1(input))
    }

    @Test
    fun part1_try() {
        val input = readInputListString("src/day06/inputs/input.txt")
        assertTrue(part1(input) > 1113)
    }

    @Test
    fun part2() {
        val input = readInputListString("test/day06/inputs/example.txt")
        val knownPositions = mapOf(
            "1" to Position(11, 20),
            "2" to Position(10, 22),
            "3" to Position(12, 20),
        )
        assertEquals(Position(12, 22), part2(input, knownPositions, "7"))
    }
}
