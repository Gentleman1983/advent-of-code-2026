package de.havox_design.aoc2026.day06

class ObscuredAirfield(private var filename: String) {
    private val data = LightingSystem
        .parse(getResourceAsText(filename))

    fun processPart1(): Any =
        data
            .corners
            .map { data.distancesFrom(it) }
            .reduce { acc, pairs ->
                acc.intersect(pairs)
            }
            .single()
            .first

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
