package de.havox_design.aoc2026.day08

class WordPass(private var filename: String) {
    private val data = getResourceAsText(filename)

    fun processPart1(): Any =
        solve()

    fun processPart2(): Any =
        solve(100000000000000L)

    fun solve(offset: Long = 0L): Any {
        val seed = data[SEED]
            .substring(6)
        val start = data[START]
            .substring(16)
            .toLong() + offset
        val length = data[LENGTH]
            .substring(17)
            .toLong()

        return seed
            .findPassword(start, length)
    }

    private fun String.findPassword(start: Long, length: Long): String {
        var result = ""

        (start - 1..<start + length - 1)
            .forEach { passwordPosition ->
                result += findCharacter(passwordPosition)
            }

        return result
    }

    private fun String.findCharacter(position: Long): Char {
        if (position <= lastIndex) {
            return this[position.toInt()]
        }

        var block = length
            .toLong()
        var n = 0L

        while (block + n + 1 <= position) {
            block += n + 1
            n++
        }

        val offset = position - block
        val source = 2 * n - offset

        return findCharacter(source)
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        const val LENGTH = 2
        const val SEED = 0
        const val START = 1
    }
}
