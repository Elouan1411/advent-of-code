package utils

import kotlin.io.path.Path
import kotlin.io.path.readText

fun readInputString(path: String): List<String> =
    Path(path).readText().trim().lines()

fun readInputInt(path: String): List<Int> =
    Path(path).readText().trim().lines().map { it.toInt() }