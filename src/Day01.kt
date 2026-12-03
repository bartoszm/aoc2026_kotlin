import utils.*

fun main() {

    fun  sortedPairs(input: List<Int>, cmp: Comparator<Pair<Int,Int>>): List<Pair<Int,Int>> {
        return input.groupingBy { it }.eachCount().entries.map{it.toPair()}.sortedWith(cmp)
    }

    fun part1(input: List<String>): Int {

        val freq = sortedPairs(input.map(String::toInt)) { o1, o2 -> o2.second - o1.second }
        return freq.take(3).fold(1) { acc, e -> acc * e.first }
    }

    fun part2(input: List<String>): Int {
        val freq = sortedPairs(input.map(String::toInt)) { o1, o2 -> o1.second - o2.second }
        return freq.take(3).fold(1) { acc, e -> acc * e.first }
    }



    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("test","day01")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("real","day01")
    part1(input).println()
    part2(input).println()
}
