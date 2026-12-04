package utils

import kotlin.io.path.Path
import kotlin.io.path.readText

fun readInputListString(path: String): List<String> =
    Path(path).readText().trim().lines()

fun readInputString(path: String): String =
    Path(path).readText().trim()


fun readInputInt(path: String): List<Int> =
    Path(path).readText().trim().lines().map { it.toInt() }