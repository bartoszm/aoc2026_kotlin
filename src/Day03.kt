
import utils.*

fun main() {

    data class Square(val points: List<Point>) {
        init {
            require(points.size == 4) { "Square needs 4 points, got ${points.size}" }
        }
        constructor(p: Point, l: Int): this(listOf(
            p,
            p.first to p.second + l,
            p.first + l to p.second + l,
            p.first + l to p.second,
        ))
        fun rotateClockwise():  Square {
            val rotation = listOf(0 to 1, 1 to 0, 0 to -1, -1 to 0)
            return Square(points.zip(rotation).map { i -> i.first + i.second })
        }


    }


    fun List<List<Boolean>>.allTrees(input: Square): Boolean {
        return try {
            input.points.all { e -> this[e.first][e.second] }
        } catch (_: IndexOutOfBoundsException) {
            false
        }
    }

    fun part1(input: List<String>): Int {

        val trees = input.convert { l -> l.map{ it == '#'} }

        fun isSquare(start: Pair<Int,Int>, length: Int)= trees.allTrees(Square(start,length))

        return sequence {
            for (r in trees.indices) {
                for (c in trees[r].indices) {
                    for (l in 1..trees.lastIndex) {
                        yield(isSquare(Pair(r,c), l))
                    }
                }
            }
        }.count { it }
    }

    fun part2(input: List<String>): Int {
        val trees = input.convert { l -> l.map{ it == '#'} }


        fun toSquares(start: Point, length: Int) = sequence {
            var sq = Square(start,length)
            yield(sq)
            repeat(length-1) { sq = sq.rotateClockwise();  yield(sq)}
        }


        return sequence {
            for (r in trees.indices) {
                for (c in trees[r].indices) {
                    for (l in 1..trees.lastIndex) {
                        yieldAll(toSquares(Pair(r,c), l))
                    }
                }
            }
        }.count { trees.allTrees(it) }
    }


    val t1 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.
    """.trimIndent().lines()

    val t2 = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent().lines()



    check(part1(t1) == 2)
    check(part1(t2) == 30)

    val t3 = """
        .#...
        ....#
        .....
        #....
        ...#.
    """.trimIndent().lines()

    val t4 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.trimIndent().lines()

    val t5 = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """.trimIndent().lines()

    check(part2(t3) == 1)
    check(part2(t4) == 5)
    check(part2(t5) == 196)



    // Read the input from the `src/Day01.txt` file.
    val input = readInput("real","day03")
    part1(input).println()
    part2(input).println()
}
