package de.havox_design.aoc2026.day02

class FulminatingFarmland(private var filename: String) {
    private val data = getResourceAsText(filename)
        .first()
    private val order = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"

    fun processPart1(): Any =
        data
            .fold(0 to 0) { [position, distance], char ->
                val step = order
                    .drop(position + 1)
                    .indexOf(char) + 1
                (position + step) % 6 to distance + step
            }
            .second

    fun processPart2(): Any {
        val remaining = data
            .asSequence()
            .toFrequencyMap()
            .toMutableMap()

        fun count(color: Char) =
            remaining[color] ?: 0

        fun has(color: Char) =
            count(color) > 0

        fun use(color: Char, amount: Int = 1) {
            val newCount = count(color) - amount

            if (newCount > 0) {
                remaining[color] = newCount
            } else {
                remaining.remove(color)
            }
        }

        var operationsLeft = remaining
            .values
            .sum()
        var moves = 0
        var current = 0

        while (operationsLeft > 0) {
            val nextColors = order
                .drop(current + 1)
                .take(6)
            val bestColor = nextColors
                .last()
            val bestCount = count(bestColor)

            if (bestCount > 0) {
                moves += 6 * bestCount
                operationsLeft -= bestCount
                use(bestColor, bestCount)
            }

            val next = (5 downTo 1)
                .firstOrNull { has(nextColors[it - 1]) } ?: break

            use(nextColors[next - 1])
            current = (current + next) % 6
            moves += next
            operationsLeft--
        }

        return moves
    }

    private fun <T> Sequence<T>.toFrequencyMap() =
        groupingBy { it }
            .eachCount()

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
