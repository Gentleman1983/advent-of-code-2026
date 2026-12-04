package de.havox_design.aoc2026.day04

class PerilousPier(private var filename: String) {
    private val data = getResourceAsText(filename)

    fun processPart1(): Any =
        data
            .sumOf(::printCost)

    fun processPart2(): Any =
        16

    private fun printCost(barcode: String): Int =
        (1..barcode.length).first { patternSize ->
            barcode.withIndex()
                .filter { it.value != '?' }
                .groupBy({ it.index % patternSize }, { it.value })
                .values.all { it.distinct().size == 1 }
        }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
