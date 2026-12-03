package de.havox_design.aoc2026.day03

enum class OperationMode {
    FIXED,
    ROTATED;

    public fun solve(input: List<String>): Int {
        var counter = 0

        input
            .forEachIndexed { y, row ->
                row
                    .forEachIndexed { x, positionChar ->
                        if (positionChar == TREE) {
                            counter += findSquares(input, x, y)
                        }
                    }
            }

        return counter
    }

    private fun findSquares(input: List<String>, x: Int, y: Int): Int =
        when (this) {
            FIXED -> findRegularSquares(input, x, y)
            ROTATED -> findRotatedSquares(input, x, y)
        }

    private fun findRegularSquares(input: List<String>, x: Int, y: Int): Int {
        val maxDimension = minOf(input.lastIndex - y, input[y].lastIndex - x)

        return (1..maxDimension).count { j ->
            isSquare(input, x, y, 0, j)
        }
    }

    private fun findRotatedSquares(input: List<String>, x: Int, y: Int): Int {
        return input
            .indices
            .sumOf { i ->
                (1..input[y].lastIndex)
                    .count { j ->
                        isSquare(input, x, y, i, j)
                    }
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

    companion object {
        private const val TREE = '#'
    }
}