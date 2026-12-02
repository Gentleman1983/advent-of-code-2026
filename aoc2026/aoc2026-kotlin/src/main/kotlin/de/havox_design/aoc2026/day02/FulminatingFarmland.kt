package de.havox_design.aoc2026.day02

class FulminatingFarmland(private var filename: String) {
    private val data = getResourceAsText(filename)

    fun processPart1(): Any =
        0

    fun processPart2(): Any =
        0

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
