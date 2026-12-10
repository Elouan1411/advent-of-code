package day04

import utils.readInputListString

fun part1(input: List<String>): Int {
    var res = 0
    for (line in input) {
        res += findBestPrice(line)
    }
    return res
}

fun findBestPrice(line: String): Int {
    for (i in 1..<line.length) {
        if (checkForPrice(i, line)) {
            return i
        }
    }
    return line.length
}

fun checkForPrice(price: Int, line: String): Boolean {
    for (i in 1..price) {
        var expectedChar: Char? = null
        for (j in i - 1..<line.length step price) {
            if (expectedChar == null && line[j] != '?') {
                expectedChar = line[j]
            }
            if (!listOf('?', expectedChar).contains(line[j])) {
                return false
            }
        }
    }
    return true
}

// Part 2 is supposed to introduce an optimization challenge, but since Part 1 was already implemented efficiently, it wasn't an issue.
fun part2(input: List<String>): Int {
    return findBestPrice(input.joinToString(""))
}

fun main() {
    val input = readInputListString("src/day04/inputs/input.txt")
    println("Part 1: ${part1(input)}")
    println("Part 2: ${part2(input)}")
}
