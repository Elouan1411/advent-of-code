package day05

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day05Test {
    @Test
    fun part1() {
        assertEquals(4268, part1("[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }

    @Test
    fun part2() {
        assertEquals(35332647, part2("[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }

}
