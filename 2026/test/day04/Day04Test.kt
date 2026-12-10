package day04

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day04Test {
    @Test
    fun part1_1() {
        val input = listOf("rgbrgbrgbr")
        assertEquals(3, part1(input))
    }

    @Test
    fun part1_2() {
        val input = listOf("?rv")
        assertEquals(2, part1(input))
    }

    @Test
    fun part1_3() {
        val input = listOf("o??v???y")
        assertEquals(5, part1(input))
    }

    @Test
    fun part1_4() {
        val input = listOf("??bg?v??")
        assertEquals(4, part1(input))
    }

    @Test
    fun part1_5() {
        val input = listOf("??b?????")
        assertEquals(1, part1(input))
    }

    @Test
    fun part1_6() {
        val input = listOf("???")
        assertEquals(1, part1(input))
    }

    @Test
    fun part2() {
        val input = listOf(
            "rro??",
            "?g",
            "?g???",
            "??r?????",
            "??g?",
            "??",
            "yy?v?o",
            "???v",
            "b?g??",
            "?y??v?or",
            "????r?o",
            "??",
            "?????",
            "?r??v?r"
        )
        assertEquals(16, part2(input))
    }
}
