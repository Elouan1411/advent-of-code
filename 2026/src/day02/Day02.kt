package day02

import utils.readInputString

fun part1(input: String): Int {
    var dist = distBetween('r', input[0])
    for (i in 0 until input.length - 1) {
        dist += distBetween(input[i], input[i+1])
    }
    return dist
}

fun part2(input: String): Int {
    val map = string2Map(input) as MutableMap<Char, Int>
    var current = 'r'
    var dist = 0

    repeat(input.length) {
        val next = getBestDistAvailable(current, map)
        map[next] = (map.getOrDefault(next, 0) - 1).coerceAtLeast(0)
        dist += distBetween(current, next)
        current = next
    }
    return dist
}

fun distBetween(a: Char, b: Char): Int {
    val pattern = "roygbvroygbv"
    val posA = pattern.indexOf(a)
    var posB = pattern.indexOf(b)
    if (posB <= posA) posB = pattern.lastIndexOf(b)
    return posB - posA
}

fun getBestDistAvailable(a: Char, map: Map<Char, Int>): Char {
    val pattern = "roygbvroygbv"
    val indexBestLetter = pattern.lastIndexOf(a)
    for(i in 0 until pattern.length/2){
        val quantityOfBestLetter = map.getOrDefault(pattern[indexBestLetter-i], 0)
        if (quantityOfBestLetter > 0) return pattern[indexBestLetter-i]
    }
    return a
}

fun string2Map(string: String): Map<Char, Int> {
    val map = mutableMapOf<Char, Int>()
    for (char in string) map[char] = map.getOrDefault(char, 0) + 1
    return map
}


fun main() {
    println("Part 1: ${part1(readInputString("src/day02/inputs/input.txt"))}")
    println("Part 2: ${part2(readInputString("src/day02/inputs/input.txt"))}")
}
