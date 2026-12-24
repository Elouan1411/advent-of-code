package day08

import utils.readInputListString

fun part1(input: List<String>): String {
    val seed = input[0].split(':').last().trim()
    val start = input[1].split(':').last().trim().toInt()
    val length = input[2].split(':').last().trim().toInt()

    var current = seed
    var i = 0
    while (current.length < start + length) {
        val extract = current.substring(i, 2 * i + 1)
        current += extract.reversed()
        i++
    }
    return current.substring(start - 1, start - 1 + length)
}

fun part2(input: List<String>): String {
    val seed = input[0].split(':').last().trim()
    val start = input[1].split(':').last().trim().toInt() + 100000000000000
    val length = input[2].split(':').last().trim().toInt()

    val password = buildString {
        for (offset in 0 until length) {
            append(charAt(seed, start + offset - 1))
        }
    }

    return password
}

private fun charAt(seed: String, initialPos: Long): Char {
    var pos = initialPos
    val s = seed.length.toLong()

    while (pos >= s) {
        val t = pos - s

        var k = ((kotlin.math.sqrt(8.0 * t + 1.0) - 1.0) / 2.0).toLong()
        while (k * (k + 1) / 2 <= t) k++
        while (k > 1 && (k - 1) * k / 2 > t) k--

        val blockStart = (k - 1) * k / 2
        val offset = t - blockStart

        pos = 2 * k - 2 - offset
    }

    return seed[pos.toInt()]
}

fun main() {
    val input = readInputListString("src/day08/inputs/input.txt")
    println("Part 1: ${part1(input)}")
    println("Part 2: ${part2(input)}")
}
