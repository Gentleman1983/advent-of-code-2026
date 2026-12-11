package de.havox_design.aoc2026.day11

class SprawlingWarehouse(private var filename: String) {
    private val data = getResourceAsText(filename)

    fun processPart1(): Any =
        data
            .map { line ->
                Rule.fromString(line)
            }.computeFor(ITEM_NUMBER)

    fun processPart2(): Any =
        0

    private fun List<Rule>.computeFor(start: Long): Long {
        return fold(start) { acc, rule ->
            rule.execute(acc)
        }
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        const val ITEM_NUMBER = 2026L
    }
}
