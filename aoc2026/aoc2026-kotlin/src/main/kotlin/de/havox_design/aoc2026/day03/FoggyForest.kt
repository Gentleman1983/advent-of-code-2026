package de.havox_design.aoc2026.day03

class FoggyForest(private var filename: String) {
    private val data = getResourceAsText(filename)


    fun processPart1(): Any =
        data
            .solve()

    fun processPart2(): Any =
        1

    private fun List<String>.solve(): Int {
        var counter = 0

        forEachIndexed { y, row ->
            row
                .forEachIndexed { x, positionChar ->
                if (positionChar == TREE) {
                    counter += findSquares(this, x, y)
                }
            }
        }

        return counter
    }

    private fun findSquares(input: List<String>, x: Int, y: Int): Int {
        val maxDimension = minOf(input.lastIndex - y, input[y].lastIndex - x)

        return (1..maxDimension).count { j ->
            isSquare(input, x, y, 0, j)
        }
    }

    private fun isSquare(input: List<String>, x: Int, y: Int, i: Int, j: Int): Boolean {
        if (y - i !in input.indices) {
            return false
        }

        if (y + j !in input.indices) {
            return false
        }

        if (x + j + i !in input.indices) {
            return false
        }

        return input[y - i][x + j] == TREE
                && input[y - i + j][x + j + i] == TREE
                && input[y + j][x + i] == TREE
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        private const val TREE = '#'
    }
}
