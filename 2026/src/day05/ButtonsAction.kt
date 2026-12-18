package day05


fun append(nb: Int, res: Int): Int {
    val begin = if (res == 0) "" else res.toString()
    return (begin + nb.toString()).toInt()
}

fun multiply(nb: Int, res: Int): Int = nb * res

fun divide(nb: Int, res: Int): Int = res / nb

fun replace(a: Int, b: Int, res: Int): Int {
    return res.toString().replace(a.toString(), b.toString()).toInt()
}

fun toOctal(res: Int): Int = res.toString(8).toInt()

fun backspace(res: Int): Int = if (res < 10) 0 else {
    res.toString().dropLast(1).toInt()
 }