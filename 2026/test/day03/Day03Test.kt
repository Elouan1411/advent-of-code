package day03

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day03Test {

    @Test
    fun part1_1square_1() {
        val input = listOf(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        )
        assertEquals(1, part1(input))
    }

    @Test
    fun part1_1square_2() {
        val input = listOf(
            ".#..#",
            ".....",
            ".....",
            ".#..#",
            "....."
        )
        assertEquals(1, part1(input))
    }

    @Test
    fun part1_1square_3() {
        val input = listOf(
            ".....",
            ".....",
            ".##..",
            ".##..",
            "....."
        )
        assertEquals(1, part1(input))
    }

    @Test
    fun part1_1square_4() {
        val input = listOf(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        )
        assertEquals(1, part1(input))
    }

    @Test
    fun part1_2square_1() {
        val input = listOf(
            "#..#",
            ".##.",
            ".##.",
            "#..#"
        )
        assertEquals(2, part1(input))
    }

    @Test
    fun part1_2square_2() {
        val input = listOf(
            "#...#",
            ".....",
            "..#.#",
            ".....",
            "#.#.#"
        )
        assertEquals(2, part1(input))
    }

    @Test
    fun part1_2square_3() {
        val input = listOf(
            "#...#..",
            ".......",
            "..#...#",
            ".......",
            "#...#..",
            ".......",
            "..#...#"
        )
        assertEquals(2, part1(input))
    }

    @Test
    fun part1_2square_4() {
        val input = listOf(
            ".##..",
            ".##.#",
            ".....",
            "#.##.",
            "..##."
        )
        assertEquals(2, part1(input))
    }

    @Test
    fun part1_5square_1() {
        val input = listOf(
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#"
        )
        assertEquals(5, part1(input))
    }

    @Test
    fun part1_30square_1() {
        val input = listOf(
            "#####",
            "#####",
            "#####",
            "#####",
            "#####"
        )
        assertEquals(30, part1(input))
    }

    @Test
    fun part2_1square_1() {
        val input = listOf(
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        )
        assertEquals(1, part2(input))
    }

    @Test
    fun part2_1square_2() {
        val input = listOf(
            ".#...",
            "....#",
            ".....",
            "#....",
            "...#."
        )
        assertEquals(1, part2(input))
    }

    @Test
    fun part2_1square_3() {
        val input = listOf(
            "..#..",
            ".....",
            "#...#",
            ".....",
            "..#.."
        )
        assertEquals(1, part2(input))
    }

    @Test
    fun part2_1square_4() {
        val input = listOf(
            "....#..",
            ".......",
            "#......",
            ".......",
            "......#",
            ".......",
            "..#...."
        )
        assertEquals(1, part2(input))
    }

    @Test
    fun part2_6square_1() {
        val input = listOf(
            "#..#..#",
            ".......",
            ".......",
            "#..#..#",
            ".......",
            ".......",
            "#..#..#"
        )
        assertEquals(6, part2(input))
    }

    @Test
    fun part2_6square_2() {
        val input = listOf(
            "..#....",
            "....#..",
            ".#....#",
            "...#...",
            "#....#.",
            "..#....",
            "....#.."
        )
        assertEquals(6, part2(input))
    }

    @Test
    fun part2_5square_1() {
        val input = listOf(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        )
        assertEquals(5, part2(input))
    }

    @Test
    fun part2_196square_1() {
        val input = listOf(
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######"
        )
        assertEquals(196, part2(input))
    }
}
