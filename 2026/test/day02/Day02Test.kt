package day02

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day02Test {
    @Test
    fun distBetween() {
        assertEquals(2,distBetween('r','y'))
        assertEquals(6,distBetween('r','r'))
        assertEquals(5,distBetween('r','v'))
        assertEquals(1,distBetween('v','r'))
    }

    @Test
    fun example1Part1() {
        assertEquals(11, part1("roygbv"))
    }

    @Test
    fun example2Part1() {
        assertEquals(30, part1("vbgyor"))
    }

    @Test
    fun example3Part1() {
        assertEquals(35, part1("vvvvvv"))
    }

    @Test
    fun example1Part2() {
        assertEquals(33, part2("vrvbvg"))
    }

    @Test
    fun example2Part2() {
        assertEquals(55, part2("groovyyoyo"))
    }

    @Test
    fun example3Part2() {
        assertEquals(103, part2("roygbvroygbvroygbv"))
    }
}