package de.havox_design.aoc2026.day02

class FulminatingFarmland(private var filename: String) {
    private val data = getResourceAsText(filename)
        .first()
    private val order = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"

    fun processPart1(): Any =
        data
            .fold(0 to 0) { (position, distance), char ->
                val step = order.drop(position + 1).indexOf(char) + 1
                (position + step) % 6 to distance + step
            }
            .second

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
