import utils.*

fun main() {
    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)

    val mapping = "roygbv".mapIndexed { index, ch -> ch to index }.toMap()


    fun distance(from: Char, to: Char): Int {
        if (from == to) return mapping.size
        return (mapping[to]!! - mapping[from]!! + mapping.size)  % mapping.size
    }

    fun distance(s: String) = s.fold('r' to 0) {acc, n -> n to distance(acc.first, n) + acc.second}.second


    fun part1(input: List<String>): Int {

        return distance(input.first())
    }

    fun part2(input: List<String>): Int {
        val freq = input.first().groupingBy { it }.eachCount().toMutableMap()
        var current = 'r'
        var sum = 0

        fun max(c: Char) = freq.keys.map{k -> k to distance(c, k)}.maxBy { it.second }.first

        while (freq.isNotEmpty()) {
            val next = max(current)
            sum += (freq[next]!! - 1) * 6 + distance(current, next)
            freq.remove(next)
            current = next
        }
        return sum
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part2(listOf("vrvbvg")) == 33)


    // Read the input from the `src/Day01.txt` file.
    val input = readInput("real","day02")
    part1(input).println()
    part2(input).println()
}
