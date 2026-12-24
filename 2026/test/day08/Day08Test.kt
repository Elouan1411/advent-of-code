package day08

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import utils.readInputListString

class Day08Test {
    @Test
    fun part1() {
        val input = readInputListString("test/day08/inputs/example.txt")
        assertEquals("dceacbed", part1(input))
    }

    @Test
    fun part2() {
        val input = readInputListString("test/day08/inputs/example.txt")
        assertEquals("edebcaac", part2(input))
    }
}
