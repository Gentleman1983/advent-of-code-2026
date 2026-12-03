package de.havox_design.aoc2026.day03

class FoggyForest(private var filename: String) {
    private val data = getResourceAsText(filename)


    fun processPart1(): Any =
        OperationMode
            .FIXED
            .solve(data)

    fun processPart2(): Any =
        OperationMode
            .ROTATED
            .solve(data)

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
