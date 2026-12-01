package de.havox_design.aoc2026.day01

class DustyShed(private var filename: String) {
    private val data = parseData( getResourceAsText(filename) )

    fun processPart1(): Any =
        data
            .takeLast(3)
            .fold(1L) { product, id ->
                product * id
            }

    fun processPart2(): Any =
        data
            .take(3)
            .fold(1L) { product, id ->
                product * id
            }

    private fun parseData(data: List<String>) =
        data
            .groupBy { it }
            .values
            .sortedBy { it.size }
            .map { it.first().toLong() }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
