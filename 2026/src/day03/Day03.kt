package day03

import utils.readInputListString

fun part1(input: List<String>): Int {
    var nbSquare = 0
    for (i in 0 until input.size - 1) {
        for (j in 0 until input[i].length - 1) {
            if (input[i][j] == '#') {
                for (i2 in i + 1 until input.size) {
                    if (
                        input[i2][j] == '#'
                        && j + i2 - i < input[i].length
                        && input[i2][j + i2 - i] == '#'
                        && input[i][j + i2 - i] == '#'
                    ) {
                        nbSquare++
                    }
                }
            }
        }
    }
    return nbSquare
}

fun part2(input: List<String>): Int {
    var nbSquare = 0
    for (i in 0 until input.size - 1) {
        for (j in 0 until input[i].length - 1) {
            if (input[i][j] == '#') {
                for (i2 in i until input.size) {
                    for (j2 in j + 1 until input[i2].length) {
                        val dec1 = j2 - j
                        val dec2 = i2 - i
                        val i3 = i2 + dec1
                        val j3 = j2 - dec2
                        val i4 = i3 - dec2
                        val j4 = j3 - dec1
                        if (
                            input[i2][j2] == '#'
                            && i3 in 0..<input.size
                            && j3 in 0..<input[i].length
                            && input[i3][j3] == '#'
                            && i4 in 0..<input.size
                            && j4 in 0..<input[i].length
                            && input[i4][j4] == '#'
                        ) {
                            nbSquare++
                        }
                    }
                }
            }
        }
    }
    return nbSquare
}

fun main() {
    println("Part 1: ${part1(readInputListString("src/day03/inputs/input.txt"))}")
    println("Part 2: ${part2(readInputListString("src/day03/inputs/input.txt"))}")
}
