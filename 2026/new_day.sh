#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 || ! "$1" =~ ^[0-9]+$ ]]; then
    echo "Usage: $0 <day> (e.g. $0 4)"
    exit 1
fi

DAY=$(printf "%02d" "$((10#$1))")
ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"

SRC_DIR="$ROOT_DIR/src/day$DAY"
TEST_DIR="$ROOT_DIR/test/day$DAY"

if [[ -e "$SRC_DIR" || -e "$TEST_DIR" ]]; then
    echo "Error: day$DAY already exists."
    exit 1
fi

mkdir -p "$SRC_DIR/inputs" "$TEST_DIR/inputs"

cat <<EOF > "$SRC_DIR/Day$DAY.kt"
package day$DAY

import utils.readInputListString

fun part1(input: List<String>): Int {
    return 0
}

fun part2(input: List<String>): Int {
    return 0
}

fun main() {
    val input = readInputListString("src/day$DAY/inputs/input.txt")
    println("Part 1: \${part1(input)}")
    println("Part 2: \${part2(input)}")
}
EOF

cat <<EOF > "$TEST_DIR/Day${DAY}Test.kt"
package day$DAY

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import utils.readInputListString

class Day${DAY}Test {
    @Test
    fun part1() {
        val input = readInputListString("test/day$DAY/inputs/example.txt")
        assertEquals(0, part1(input))
    }

    @Test
    fun part2() {
        val input = readInputListString("test/day$DAY/inputs/example.txt")
        assertEquals(0, part2(input))
    }
}
EOF

echo "day$DAY ready:"
echo "  - src/day$DAY/Day$DAY.kt"
echo "  - src/day$DAY/inputs/"
echo "  - test/day$DAY/Day${DAY}Test.kt"
echo "  - test/day$DAY/inputs/"
