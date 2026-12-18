package day05

fun part1(input: String): Int {
    val list = string2list(input)
    val res = mutableSetOf(0)
    repeat(3){
        val resBefore = res.toSet()
        for (nb in resBefore){
            for (button in list){
                res.add(applyButton(button, nb))
            }
        }
    }
    return res.sum()
}

fun string2list(input: String): List<String> {
    val regex = Regex("""\[(.*?)]""")
    return regex.findAll(input).map { it.groupValues[1] }.toList()
}

fun applyButton(button: String, res: Int): Int{
    return when {
        button.matches(Regex("""^\d+$""")) -> append(button.toInt(), res)
        button.matches(Regex("""^\*\d+$""")) -> multiply(button.drop(1).toInt(), res)
        button.matches(Regex("""^/\d+$""")) -> divide(button.drop(1).toInt(), res)
        button.matches(Regex("""^\d+->\d+$""")) -> {
            val (from, to) = button.split("->").map(String::toInt)
            replace(from, to, res)
        }
        button.equals("oct", ignoreCase = true) -> toOctal(res)
        button.equals("bksp", ignoreCase = true) -> backspace(res)
        else -> throw IllegalArgumentException("Unknown button: $button")
    }
}

fun part2(input: String): Int {
    val list = string2list(input)
    val res = mutableSetOf(0)
    var hasChanged = true
    while(hasChanged){
        hasChanged = false
        val resBefore = res.toSet()
        for (nb in resBefore){
            for (button in list){
                val result = applyButton(button, nb)
                if (result.toString().length <= 4 && res.add(result)) {
                    hasChanged = true
                }
            }
        }
    }
    return res.sum()
}

fun main() {
    println("Part 1: ${part1("[0->7] [/2] [1] [*8] [1->9] [oct] [*7] [bksp] [3]")}")
    println("Part 2: ${part2("[0->7] [/2] [1] [*8] [1->9] [oct] [*7] [bksp] [3]")}")
}
