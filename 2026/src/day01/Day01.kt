package day01

import utils.readInputInt

fun part1(input: List<Int>): Int {
    val dictionary = mutableMapOf<Int, Int>()
    for (nb in input) dictionary[nb] = dictionary.getOrDefault(nb, 0) + 1
    return dictionary.entries.sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .fold(1) { acc, n -> acc * n }
}

fun part2(input: List<Int>): Int {
    val dictionary = mutableMapOf<Int, Int>()
    for (nb in input) dictionary[nb] = dictionary.getOrDefault(nb, 0) + 1
    return dictionary.entries.sortedBy { it.value }
        .take(3)
        .map { it.key }
        .fold(1) { acc, n -> acc * n }
}

fun main() {
    println("Part 1: ${part1(readInputInt("src/day01//inputs/input.txt"))}")
    println("Part 2: ${part2(readInputInt("src/day01//inputs/input.txt"))}")
}
